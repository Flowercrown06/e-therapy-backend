package az.nexus.etherapybackend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Table(name = "psychologists")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Psychologist {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name = "user_id", referencedColumnName = "id", nullable = false)
    private User user;

    @NotBlank(message = "Ad boş qala bilməz")
    @Column(nullable = false)
    private String name;

    @NotBlank(message = "Soyad boş qala bilməz")
    @Column(nullable = false)
    private String surname;

    @NotBlank(message = "İxtisaslaşma sahəsi boş qala bilməz")
    @Column(nullable = false)
    private String specialization;

    @Min(value = 0, message = "Təcrübə mənfi ola bilməz")
    @Column(nullable = false)
    private Integer experience;

    @NotBlank(message = "Təhsil məlumatı boş qala bilməz")
    @Column(nullable = false, columnDefinition = "TEXT")
    private String education;

    @Column(columnDefinition = "TEXT")
    private String certificates;   ///entity hazirla

    @Column(columnDefinition = "TEXT")
    private String bio;

    @NotBlank(message = "Dildən ən azı biri qeyd olunmalıdır")
    private String languages;

    @DecimalMin(value = "0.0", message = "Reytinq minimum 0 ola bilər")
    @DecimalMax(value = "5.0", message = "Reytinq maksimum 5 ola bilər")
    @Column(nullable = false)
    private Double rating = 0.0;
}