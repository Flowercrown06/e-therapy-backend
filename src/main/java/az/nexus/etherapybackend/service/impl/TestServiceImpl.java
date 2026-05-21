package az.nexus.etherapybackend.service.impl;

import az.nexus.etherapybackend.dto.request.AnswerSubmission;
import az.nexus.etherapybackend.dto.request.TestSubmission;
import az.nexus.etherapybackend.dto.response.TestResultResponse;
import az.nexus.etherapybackend.entity.*;
import az.nexus.etherapybackend.enums.RiskLevel;
import az.nexus.etherapybackend.exception.ResourceNotFoundException;
import az.nexus.etherapybackend.repository.ResultRepository;
import az.nexus.etherapybackend.repository.TestRepository;
import az.nexus.etherapybackend.service.TestService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class TestServiceImpl implements TestService {

    private final TestRepository testRepository;
    private final ResultRepository resultRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Test> getAllTests() {
        log.info("Fetching all psychological tests");
        return testRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Test getTestById(Long id) {
        log.info("Fetching test by ID with questions and answers: {}", id);
        return testRepository.findByIdWithQuestionsAndAnswers(id)
                .orElseThrow(() -> new ResourceNotFoundException("Test not found with ID: " + id));
    }

    @Override
    @Transactional
    public TestResultResponse submitTest(TestSubmission submission) {
        log.info("Processing test submission for test ID: {}", submission.testId());

         Test test = testRepository.findByIdWithQuestionsAndAnswers(submission.testId())
                .orElseThrow(() -> new ResourceNotFoundException("Test not found with ID: " + submission.testId()));

        int totalScore = 0;

         for (AnswerSubmission answerSub : submission.answers()) {
            Question question = test.getQuestions().stream()
                    .filter(q -> q.getId().equals(answerSub.questionId()))
                    .findFirst()
                    .orElseThrow(() -> new ResourceNotFoundException("Question not found ID: " + answerSub.questionId()));

            Answer answer = question.getAnswers().stream()
                    .filter(a -> a.getId().equals(answerSub.answerId()))
                    .findFirst()
                    .orElseThrow(() -> new ResourceNotFoundException("Answer not found ID: " + answerSub.answerId()));

            totalScore += answer.getScore();
        }


        RiskLevel riskLevel;
        String recommendation;

        if (totalScore <= 10) {
            riskLevel = RiskLevel.LOW;
            recommendation = "Psixoloji vəziyyətiniz stabil görünür. Gündəlik stressinizi idarə etmək üçün meditasiya və yürüşlər tövsiyə olunur.";
        } else if (totalScore <= 20) {
            riskLevel = RiskLevel.MEDIUM;
            recommendation = "Yüngül və ya orta dərəcəli gərginlik müşahidə olunur. Bloq məqalələrimizi oxumağınız və ya ön seans almağınız faydalı ola bilər.";
        } else {
            riskLevel = RiskLevel.HIGH;
            recommendation = "Yüksək dərəcəli gərginlik/stres müəyyən edildi. Təxirə salmadan peşəkar psixoloqlarımızla əlaqə saxlayıb seans təyin etməniz tövsiyə olunur.";
        }



        Result result = Result.builder()
                .userId(1L)
                .testId(test.getId())
                .totalScore(totalScore)
                .riskLevel(riskLevel)
                .recommendation(recommendation)
                .createdAt(LocalDateTime.now())
                .build();

        resultRepository.save(result);
        log.info("Test result saved. Score: {}, Risk: {}", totalScore, riskLevel);

        return TestResultResponse.builder()
                .totalScore(totalScore)
                .riskLevel(riskLevel)
                .recommendation(recommendation)
                .build();
    }
}