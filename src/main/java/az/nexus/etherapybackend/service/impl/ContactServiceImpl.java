package az.nexus.etherapybackend.service.impl;

import az.nexus.etherapybackend.dto.request.ContactRequest;
import az.nexus.etherapybackend.dto.response.ContactResponse;
import az.nexus.etherapybackend.entity.Contact;
import az.nexus.etherapybackend.mapper.ContactMapper;
import az.nexus.etherapybackend.repository.ContactRepository;
import az.nexus.etherapybackend.service.ContactService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ContactServiceImpl implements ContactService {

    private final ContactRepository contactRepository;
    private final ContactMapper contactMapper;

    @Override
    @Transactional
    public void submitContactForm(ContactRequest request) {
        log.info("Submitting contact form from email: {}", request.email());
        Contact message = contactMapper.toEntity(request);
        message.setCreatedAt(LocalDateTime.now());
        contactRepository.save(message);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ContactResponse> getAllMessages() {
        log.info("Admin fetching all contact messages");
        List<Contact> messages = contactRepository.findAll();
        return contactMapper.toResponseList(messages);
    }
}