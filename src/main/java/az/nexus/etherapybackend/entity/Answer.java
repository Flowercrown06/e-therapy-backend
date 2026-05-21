package az.nexus.etherapybackend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Table(name = "answers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Answer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Cavab mətni boş ola bilməz")
    @Column(nullable = false)
    private String text;

    @Min(value = 0, message = "Xal mənfi ola bilməz")
    @Column(nullable = false)
    private Integer score;
}