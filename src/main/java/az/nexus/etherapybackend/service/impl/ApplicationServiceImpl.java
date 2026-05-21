package az.nexus.etherapybackend.service.impl;

import az.nexus.etherapybackend.dto.response.ApplicationResponse;
import az.nexus.etherapybackend.entity.Application;
import az.nexus.etherapybackend.exception.FileStorageException;
import az.nexus.etherapybackend.mapper.ApplicationMapper;
import az.nexus.etherapybackend.repository.ApplicationRepository;
import az.nexus.etherapybackend.service.ApplicationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class ApplicationServiceImpl implements ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final ApplicationMapper applicationMapper;
    private final Path fileStorageLocation = Paths.get("uploads/cvs").toAbsolutePath().normalize();

    @Override
    @Transactional
    public void submitApplication(String name, String email, String coverLetter, MultipartFile cvFile) {
        log.info("Submitting application for email: {}", email);

        String fileName = UUID.randomUUID().toString() + "_" + cvFile.getOriginalFilename();
        try {
            Files.createDirectories(this.fileStorageLocation);
            Path targetLocation = this.fileStorageLocation.resolve(fileName);
            Files.copy(cvFile.getInputStream(), targetLocation, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException ex) {
            throw new FileStorageException("CV faylı yaddaşa yazılarkən xəta baş verdi: " + fileName, ex);
        }

        Application application = Application.builder()
                .name(name)
                .email(email)
                .coverLetter(coverLetter)
                .cvFilePath(fileName)
                .appliedAt(LocalDateTime.now())
                .build();

        applicationRepository.save(application);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ApplicationResponse> getAllApplications() {
        log.info("Admin fetching all job applications");
        List<Application> applications = applicationRepository.findAll();
        return applicationMapper.toResponseList(applications);
    }
}