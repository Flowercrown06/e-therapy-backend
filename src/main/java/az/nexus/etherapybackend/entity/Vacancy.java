package az.nexus.etherapybackend.entity;

import az.nexus.etherapybackend.enums.WorkType;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.hibernate.jdbc.Work;

@Entity
@Table(name = "vacancies")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vacancy {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Vakansiya başlığı boş ola bilməz")
    @Column(nullable = false)
    private String title;

    @NotBlank(message = "Məkan qeyd olunmalıdır")
    private String location;

    @NotBlank(message = "İş növü qeyd olunmalıdır")
    private WorkType type;

    @NotBlank(message = "Təsvir boş ola bilməz")
    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    @NotBlank(message = "Tələblər boş ola bilməz")
    @Column(nullable = false, columnDefinition = "TEXT")
    private String requirements;
}