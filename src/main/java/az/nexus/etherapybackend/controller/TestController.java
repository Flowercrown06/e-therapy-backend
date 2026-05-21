package az.nexus.etherapybackend.controller;


import az.nexus.etherapybackend.dto.request.TestSubmission;
import az.nexus.etherapybackend.dto.response.TestResultResponse;
import az.nexus.etherapybackend.entity.Test;
import az.nexus.etherapybackend.service.TestService;
import az.nexus.etherapybackend.service.ResultService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tests")
@RequiredArgsConstructor
public class TestController {

    private final TestService testService;


    @GetMapping
    public ResponseEntity<List<Test>> getAllTests() {
        return ResponseEntity.ok(testService.getAllTests());
    }


    @GetMapping("/{id}")
    public ResponseEntity<Test> getTestById(@PathVariable Long id) {
        return ResponseEntity.ok(testService.getTestById(id));
    }


    @PostMapping("/submit")
    public ResponseEntity<TestResultResponse> submitTest(@RequestBody TestSubmission submission) {
        return ResponseEntity.ok(testService.submitTest(submission));
    }
}