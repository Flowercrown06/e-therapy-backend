package az.nexus.etherapybackend.controller;


import az.nexus.etherapybackend.dto.request.VacancyRequest;
import az.nexus.etherapybackend.dto.response.VacancyResponse;
import az.nexus.etherapybackend.service.VacancyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/vacancies")
@RequiredArgsConstructor
public class VacancyController {

    private final VacancyService vacancyService;


    @GetMapping
    public ResponseEntity<List<VacancyResponse>> getAllVacancies() {
        return ResponseEntity.ok(vacancyService.getAllVacancies());
    }


    @GetMapping("/{id}")
    public ResponseEntity<VacancyResponse> getVacancyById(@PathVariable Long id) {
        return ResponseEntity.ok(vacancyService.getVacancyById(id));
    }


    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> createVacancy(@RequestBody VacancyRequest request) {
        vacancyService.createVacancy(request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}