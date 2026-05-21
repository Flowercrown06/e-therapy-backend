package az.nexus.etherapybackend.service;

import az.nexus.etherapybackend.dto.request.TestSubmission;
import az.nexus.etherapybackend.dto.response.TestResultResponse;
import az.nexus.etherapybackend.entity.Test;
import java.util.List;

public interface TestService {
    List<Test> getAllTests();
    Test getTestById(Long id);
    TestResultResponse submitTest(TestSubmission submission);
}