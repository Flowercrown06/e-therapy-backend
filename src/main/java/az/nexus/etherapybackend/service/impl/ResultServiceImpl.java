package az.nexus.etherapybackend.service.impl;

import az.nexus.etherapybackend.auth.MyUserDetails;
import az.nexus.etherapybackend.dto.request.AnswerSubmission;
import az.nexus.etherapybackend.dto.request.TestSubmission;
import az.nexus.etherapybackend.dto.response.TestResultResponse;
import az.nexus.etherapybackend.entity.*;
import az.nexus.etherapybackend.enums.RiskLevel;
import az.nexus.etherapybackend.exception.ResourceNotFoundException;
import az.nexus.etherapybackend.repository.ResultRepository;
import az.nexus.etherapybackend.repository.TestRepository;
import az.nexus.etherapybackend.service.ResultService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class ResultServiceImpl implements ResultService {

    private final ResultRepository resultRepository;
    private final TestRepository testRepository;

    @Override
    @Transactional
    public TestResultResponse submitTest(TestSubmission submission) {
        log.info("Processing test submission for test ID: {}", submission.testId());

        MyUserDetails currentUser = (MyUserDetails) SecurityContextHolder.getContext()
                .getAuthentication().getPrincipal();

        Test test = testRepository.findByIdWithQuestionsAndAnswers(submission.testId())
                .orElseThrow(() -> new ResourceNotFoundException("Test mövcud deyil. ID: " + submission.testId()));


        int totalScore = 0;


        for (AnswerSubmission selection : submission.answers()) {


            Question question = test.getQuestions().stream()
                    .filter(q -> q.getId().equals(selection.questionId()))
                    .findFirst()
                    .orElseThrow(() -> new ResourceNotFoundException("Sual tapılmadı ID: " + selection.questionId()));


            Answer answer = question.getAnswers().stream()
                    .filter(a -> a.getId().equals(selection.answerId()))
                    .findFirst()
                    .orElseThrow(() -> new ResourceNotFoundException("Cavab tapılmadı ID: " + selection.answerId()));

            totalScore += (answer.getScore() != null) ? answer.getScore() : 0;
        }


        RiskLevel riskLevel = calculateRiskLevel(totalScore);
        String recommendation = getRecommendation(riskLevel);


        Result result = Result.builder()
                .userId(currentUser.getUser().getId())
                .testId(test.getId())
                .totalScore(totalScore)
                .riskLevel(riskLevel)
                .recommendation(recommendation)
                .build();

        resultRepository.save(result);
        log.info("Test result successfully saved for userId: {}, testId: {}", result.getUserId(), result.getTestId());


        return TestResultResponse.builder()
                .totalScore(totalScore)
                .riskLevel(riskLevel)
                .recommendation(recommendation)
                .build();
    }

    private RiskLevel calculateRiskLevel(int score) {
        if (score <= 10) return RiskLevel.LOW;
        if (score <= 20) return RiskLevel.MEDIUM;
        return RiskLevel.HIGH;
    }

    private String getRecommendation(RiskLevel level) {
        return switch (level) {
            case LOW -> "Psixoloji vəziyyətiniz stabildir. Özünüzü gümrah hiss etmək üçün bloqlarimizi oxumağa davam edin.";
            case MEDIUM -> "Yüngül narahatlıqlar müşahidə olunur. Bir psixoloqla söhbət etməyiniz faydalı ola bilər.";
            case HIGH -> "Yüksək risk aşkarlandı. Təcili olaraq mütəxəssis dəstəyi almağınız tövsiyə olunur.";
        };
    }
}