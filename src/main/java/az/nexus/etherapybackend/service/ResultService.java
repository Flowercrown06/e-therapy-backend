package az.nexus.etherapybackend.service;

import az.nexus.etherapybackend.dto.request.TestSubmission;
import az.nexus.etherapybackend.dto.response.TestResultResponse;
import az.nexus.etherapybackend.enums.RiskLevel;

public interface ResultService {
    TestResultResponse submitTest(TestSubmission submission);

}
