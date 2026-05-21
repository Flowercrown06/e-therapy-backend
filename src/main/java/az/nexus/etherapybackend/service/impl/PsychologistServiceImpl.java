package az.nexus.etherapybackend.service.impl;

import az.nexus.etherapybackend.dto.request.PsychologistRequest;
import az.nexus.etherapybackend.dto.response.PsychologistResponse;
import az.nexus.etherapybackend.entity.Psychologist;
import az.nexus.etherapybackend.exception.ResourceNotFoundException;
import az.nexus.etherapybackend.mapper.PsychologistMapper;
import az.nexus.etherapybackend.repository.PsychologistRepository;
import az.nexus.etherapybackend.service.PsychologistService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class PsychologistServiceImpl implements PsychologistService {

    private final PsychologistRepository psychologistRepository;
    private final PsychologistMapper psychologistMapper;

    @Override
    @Transactional(readOnly = true)
    public List<PsychologistResponse> getAll() {
        log.info("Fetching all psychologists for controller");
        List<Psychologist> psychologists = psychologistRepository.findAll();
        return psychologistMapper.toResponseList(psychologists);
    }

    @Override
    @Transactional(readOnly = true)
    public PsychologistResponse getById(Long id) {
        log.info("Fetching psychologist by ID: {}", id);
        return psychologistRepository.findById(id)
                .map(psychologistMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Psychologist not found with ID: " + id));
    }

    @Override
    @Transactional
    public void create(PsychologistRequest request) {
        log.info("Admin creating a new psychologist profile: {} {}", request.name(), request.surname());
        Psychologist psychologist = psychologistMapper.toEntity(request);
        psychologist.setRating(0.0); // Yeni profil üçün ilkin standart reytinq
        psychologistRepository.save(psychologist);
    }

    @Override
    @Transactional
    public void update(Long id, PsychologistRequest request) {
        log.info("Admin updating psychologist profile ID: {}", id);
        Psychologist psychologist = psychologistRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Psychologist not found with ID: " + id));

        psychologistMapper.updateEntityFromRequest(request, psychologist);
        psychologistRepository.save(psychologist);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        log.warn("Admin deleting psychologist profile ID: {}", id);
        if (!psychologistRepository.existsById(id)) {
            throw new ResourceNotFoundException("Psychologist not found with ID: " + id);
        }
        psychologistRepository.deleteById(id);
    }
}