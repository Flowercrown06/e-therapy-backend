package az.nexus.etherapybackend.service;

import az.nexus.etherapybackend.dto.request.VacancyRequest;
import az.nexus.etherapybackend.dto.response.VacancyResponse;
import java.util.List;

public interface VacancyService {
    List<VacancyResponse> getAllVacancies();
    VacancyResponse getVacancyById(Long id);
    void createVacancy(VacancyRequest request);
}