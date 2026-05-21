package az.nexus.etherapybackend.entity;

import az.nexus.etherapybackend.enums.ReservationStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "reservations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "İstifadəçi ID boş ola bilməz")
    @Column(name = "user_id", nullable = false)
    private Long userId;

    @NotNull(message = "Psixoloq ID boş ola bilməz")
    @Column(name = "psychologist_id", nullable = false)
    private Long psychologistId;

    @NotNull(message = "Tarix seçilməlidir")
    @FutureOrPresent(message = "Rezervasiya tarixi keçmiş ola bilməz")
    @Column(nullable = false)
    private LocalDate date;

    @NotNull(message = "Saat seçilməlidir")
    @Column(nullable = false)
    private LocalTime time;

    @NotNull(message = "Status qeyd olunmalıdır")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ReservationStatus status = ReservationStatus.PENDING;
}