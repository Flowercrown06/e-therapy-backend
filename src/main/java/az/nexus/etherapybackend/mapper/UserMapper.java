package az.nexus.etherapybackend.mapper;

import az.nexus.etherapybackend.dto.response.LoginResponse;
import az.nexus.etherapybackend.dto.response.UserResponse;
import az.nexus.etherapybackend.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;
import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UserMapper {

    @Mapping(target = "role", expression = "java(user.getRole() != null ? user.getRole().name() : null)")
    @Mapping(target = "fullName", source = "user", qualifiedByName = "mapFullName")
    UserResponse toResponse(User user);

    @Mapping(source = "user.email", target = "email")
    @Mapping(expression = "java(user.getRole() != null ? user.getRole().name() : null)", target = "role")
    @Mapping(source = "token", target = "token")
    LoginResponse toLoginResponse(User user, String token);

    List<UserResponse> toResponseList(List<User> users);

    @Named("mapFullName")
    default String mapFullName(User user) {
        if (user == null) return null;
        return user.getName() + " " + user.getSurname();
    }
}