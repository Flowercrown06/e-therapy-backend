package az.nexus.etherapybackend.service;

import az.nexus.etherapybackend.dto.response.ApplicationResponse;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

public interface ApplicationService {
    void submitApplication(String name, String email, String coverLetter, MultipartFile cvFile);
    List<ApplicationResponse> getAllApplications();
}