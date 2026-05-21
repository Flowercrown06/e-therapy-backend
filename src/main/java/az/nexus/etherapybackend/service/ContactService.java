package az.nexus.etherapybackend.service;

import az.nexus.etherapybackend.dto.request.ContactRequest;
import az.nexus.etherapybackend.dto.response.ContactResponse;
import java.util.List;

public interface ContactService {
    void submitContactForm(ContactRequest request);
    List<ContactResponse> getAllMessages();
}