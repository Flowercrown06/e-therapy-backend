package az.nexus.etherapybackend.service;

import az.nexus.etherapybackend.dto.request.RegisterRequest;
import az.nexus.etherapybackend.dto.response.UserResponse;
import java.util.List;

public interface UserService {
    UserResponse registerUser(RegisterRequest request);
    UserResponse getUserById(Long id);
    List<UserResponse> getAllUsers();
}