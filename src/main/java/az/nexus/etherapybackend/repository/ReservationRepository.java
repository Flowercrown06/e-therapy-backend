package az.nexus.etherapybackend.repository;

import az.nexus.etherapybackend.entity.Reservation;
import az.nexus.etherapybackend.enums.ReservationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {


    List<Reservation> findByUserIdOrderByDateDescTimeDesc(Long userId); // İstifadəçinin öz rezervasiyalarını tarix sırası ilə gətirir

    List<Reservation> findByPsychologistIdAndDateAndStatusNot(Long psychologistId, LocalDate date, ReservationStatus status);
    /// Psixoloqun müəyyən tarixdəki aktiv (ləğv edilməmiş) rezervasiyalarını gətirir (Slot hesablamaq üçün)





    boolean existsByPsychologistIdAndDateAndTimeAndStatusNot(
            Long psychologistId, LocalDate date, LocalTime time, ReservationStatus status
    );
    //// Double booking yoxlaması: Eyni psixoloq, eyni tarix və saatda başqa aktiv seansa sahibdirmi?
}