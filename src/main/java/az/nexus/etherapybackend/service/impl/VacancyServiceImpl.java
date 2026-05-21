package az.nexus.etherapybackend.service.impl;

import az.nexus.etherapybackend.dto.request.VacancyRequest;
import az.nexus.etherapybackend.dto.response.VacancyResponse;
import az.nexus.etherapybackend.entity.Vacancy;
import az.nexus.etherapybackend.exception.ResourceNotFoundException;
import az.nexus.etherapybackend.mapper.VacancyMapper;
import az.nexus.etherapybackend.repository.VacancyRepository;
import az.nexus.etherapybackend.service.VacancyService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class VacancyServiceImpl implements VacancyService {

    private final VacancyRepository vacancyRepository;
    private final VacancyMapper vacancyMapper;

    @Override
    @Transactional(readOnly = true)
    public List<VacancyResponse> getAllVacancies() {
        log.info("Fetching all vacancies");
        List<Vacancy> vacancies = vacancyRepository.findAll();
        return vacancyMapper.toResponseList(vacancies);
    }

    @Override
    @Transactional(readOnly = true)
    public VacancyResponse getVacancyById(Long id) {
        log.info("Fetching vacancy with ID: {}", id);
        return vacancyRepository.findById(id)
                .map(vacancyMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Vacancy not found with ID: " + id));
    }

    @Override
    @Transactional
    public void createVacancy(VacancyRequest request) {
        log.info("Creating a new vacancy: {}", request.title());
        Vacancy vacancy = vacancyMapper.toEntity(request);
        vacancyRepository.save(vacancy);
    }
}