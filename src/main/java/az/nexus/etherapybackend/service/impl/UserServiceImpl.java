package az.nexus.etherapybackend.service.impl;

import az.nexus.etherapybackend.dto.request.RegisterRequest;
import az.nexus.etherapybackend.dto.response.UserResponse;
import az.nexus.etherapybackend.entity.User;
import az.nexus.etherapybackend.enums.Role;
import az.nexus.etherapybackend.exception.AlreadyExistsException;
import az.nexus.etherapybackend.exception.ResourceNotFoundException;
import az.nexus.etherapybackend.mapper.UserMapper;
import az.nexus.etherapybackend.repository.UserRepository;
import az.nexus.etherapybackend.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public UserResponse registerUser(RegisterRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new AlreadyExistsException("Bu email ilə artıq qeydiyyatdan keçilib: " + request.email());
        }

        User user = User.builder()
                .name(request.name())
                .surname(request.surname())
                .email(request.email())
                .password(passwordEncoder.encode(request.password()))
                .role(Role.USER)
                .build();

        User savedUser = userRepository.save(user);
        return userMapper.toResponse(savedUser);
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponse getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("İstifadəçi tapılmadı. ID: " + id));
        return userMapper.toResponse(user);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserResponse> getAllUsers() {
        List<User> users = userRepository.findAll();
        return userMapper.toResponseList(users);
    }
}