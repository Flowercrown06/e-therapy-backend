package az.nexus.etherapybackend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "contacts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Contact {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Ad boş ola bilməz")
    @Column(nullable = false)
    private String name;

    @NotBlank(message = "Email boş ola bilməz")
    @Email(message = "Düzgün email daxil edin")
    @Column(nullable = false)
    private String email;

    @NotBlank(message = "Mesaj hissəsi boş ola bilməz")
    @Column(nullable = false, columnDefinition = "TEXT")
    private String message;

    // Service təbəqəsi ilə tam uzlaşması üçün bura əlavə etdik (Best Practice)
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;
}