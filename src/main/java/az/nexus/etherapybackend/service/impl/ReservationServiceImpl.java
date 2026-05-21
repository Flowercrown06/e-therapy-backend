package az.nexus.etherapybackend.service.impl;

import az.nexus.etherapybackend.dto.request.ReservationRequest;
import az.nexus.etherapybackend.dto.response.ReservationResponse;
import az.nexus.etherapybackend.entity.Reservation;
import az.nexus.etherapybackend.enums.ReservationStatus;
import az.nexus.etherapybackend.exception.AlreadyExistsException;
import az.nexus.etherapybackend.exception.ResourceNotFoundException;
import az.nexus.etherapybackend.mapper.ReservationMapper;
import az.nexus.etherapybackend.repository.PsychologistRepository;
import az.nexus.etherapybackend.repository.ReservationRepository;
import az.nexus.etherapybackend.service.ReservationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ReservationServiceImpl implements ReservationService {

    private final ReservationRepository reservationRepository;
    private final PsychologistRepository psychologistRepository;
    private final ReservationMapper reservationMapper;

    @Override
    @Transactional(readOnly = true)
    public List<LocalTime> getAvailableSlots(Long psychologistId, LocalDate date) {
        log.info("Calculating available slots for psychologist ID: {} on date: {}", psychologistId, date);

        // Şirkətin standart seans saatları
        List<LocalTime> allSlots = List.of(
                LocalTime.of(9, 0), LocalTime.of(10, 0), LocalTime.of(11, 0),
                LocalTime.of(12, 0), LocalTime.of(14, 0), LocalTime.of(15, 0),
                LocalTime.of(16, 0), LocalTime.of(17, 0)
        );

        // Həmin günə aid ləğv edilməmiş (aktiv) rezervasiyaları bazadan çəkirik
        List<LocalTime> takenSlots = reservationRepository
                .findByPsychologistIdAndDateAndStatusNot(psychologistId, date, ReservationStatus.CANCELLED)
                .stream()
                .map(Reservation::getTime)
                .toList();

        // Boş saatları filterləyirik
        return allSlots.stream()
                .filter(slot -> !takenSlots.contains(slot))
                .toList();
    }

    @Override
    @Transactional
    public void createReservation(ReservationRequest request) {
        log.info("Attempting to create reservation for psychologist ID: {}", request.psychologistId());

        psychologistRepository.findById(request.psychologistId())
                .orElseThrow(() -> new ResourceNotFoundException("Psychologist not found with ID: " + request.psychologistId()));

        // Double Booking (Eyni saata iki seans düşməsi) əleyhinə mükəmməl yoxlama
        boolean isSlotTaken = reservationRepository.existsByPsychologistIdAndDateAndTimeAndStatusNot(
                request.psychologistId(), request.date(), request.time(), ReservationStatus.CANCELLED
        );

        if (isSlotTaken) {
            throw new AlreadyExistsException("Bu tarix və saatda psixoloqun artıq aktiv seansı mövcuddur.");
        }

        Reservation reservation = reservationMapper.toEntity(request);
        reservation.setStatus(ReservationStatus.PENDING); // İlkin olaraq admin təsdiqi gözləyir

        // TODO: Cari login olan istifadəçinin ID-sini set etmək (reservation.setUserId(currentUserId))

        reservationRepository.save(reservation);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReservationResponse> getMyReservations() {
        // TODO: SecurityContextHolder-dən cari istifadəçi ID-si götürülməlidir. Hələlik nümunə ID: 1L
        Long currentUserId = 1L;
        log.info("Fetching reservations for current user ID: {}", currentUserId);

        List<Reservation> reservations = reservationRepository.findByUserIdOrderByDateDescTimeDesc(currentUserId);
        return reservationMapper.toResponseList(reservations);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReservationResponse> getAllReservationsForAdmin() {
        log.info("Admin fetching all reservations in the system");
        List<Reservation> reservations = reservationRepository.findAll();
        return reservationMapper.toResponseList(reservations);
    }

    @Override
    @Transactional
    public void updateStatus(Long id, String status) {
        log.info("Admin updating status of reservation ID: {} to {}", id, status);
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation not found with ID: " + id));

        try {
            reservation.setStatus(ReservationStatus.valueOf(status.toUpperCase()));
            reservationRepository.save(reservation);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Yanlış status növü daxil edilib: " + status);
        }
    }
}