package az.nexus.etherapybackend.controller;


import az.nexus.etherapybackend.dto.response.ApplicationResponse;
import az.nexus.etherapybackend.service.ApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/v1/applications")
@RequiredArgsConstructor
public class ApplicationController {

    private final ApplicationService applicationService;


    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Void> submitApplication(
            @RequestParam("name") String name,
            @RequestParam("email") String email,
            @RequestParam("coverLetter") String coverLetter,
            @RequestPart("cvFile") MultipartFile cvFile) {

        applicationService.submitApplication(name, email, coverLetter, cvFile);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<ApplicationResponse>> getAllApplications() {
        return ResponseEntity.ok(applicationService.getAllApplications());
    }
}