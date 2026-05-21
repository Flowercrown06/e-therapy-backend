package az.nexus.etherapybackend.controller;


import az.nexus.etherapybackend.dto.request.ContactRequest;
import az.nexus.etherapybackend.dto.response.ContactResponse;
import az.nexus.etherapybackend.service.ContactService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/contact")
@RequiredArgsConstructor
public class ContactController {

    private final ContactService contactService;


    @PostMapping
    public ResponseEntity<Void> submitContactForm(@Valid @RequestBody ContactRequest request) {
        contactService.submitContactForm(request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }


    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<ContactResponse>> getAllMessages() {
        return ResponseEntity.ok(contactService.getAllMessages());
    }
}