package az.nexus.etherapybackend.entity;

import az.nexus.etherapybackend.enums.Role;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Ad boş qala bilməz")
    @Size(max = 50, message = "Ad 50 simvoldan çox ola bilməz")
    @Column(nullable = false, length = 50)
    private String name;

    @NotBlank(message = "Soyad boş qala bilməz")
    @Size(max = 50, message = "Soyad 50 simvoldan çox ola bilməz")
    @Column(nullable = false, length = 50)
    private String surname;

    @NotBlank(message = "Email boş qala bilməz")
    @Email(message = "Düzgün email formatı daxil edin")
    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @NotBlank(message = "Şifrə boş qala bilməz")
    @Size(min = 6, message = "Şifrə ən azı 6 simvol olmalıdır")
    @Column(nullable = false)
    private String password;

    @NotNull(message = "İstifadəçi rolu təyin edilməlidir")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Role role;
}