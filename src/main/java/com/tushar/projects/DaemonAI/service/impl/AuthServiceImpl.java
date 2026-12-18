package com.tushar.projects.DaemonAI.service.impl;

import com.tushar.projects.DaemonAI.dto.auth.AuthResponse;
import com.tushar.projects.DaemonAI.dto.auth.LoginRequest;
import com.tushar.projects.DaemonAI.dto.auth.SignupRequest;
import com.tushar.projects.DaemonAI.entity.User;
import com.tushar.projects.DaemonAI.error.BadRequestException;
import com.tushar.projects.DaemonAI.mapper.UserMapper;
import com.tushar.projects.DaemonAI.repository.UserRepository;
import com.tushar.projects.DaemonAI.service.AuthService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true, level = AccessLevel.PRIVATE)
public class AuthServiceImpl implements AuthService {

    UserRepository userRepository;
    UserMapper userMapper;
    PasswordEncoder passwordEncoder;

    @Override
    public AuthResponse signup(SignupRequest request) {
        userRepository.findByUsername(request.username()).ifPresent(user -> {
            throw new BadRequestException("User already exist with username: "+request.username());
        });

        User user = userMapper.toEntity(request);
        user.setPassword(passwordEncoder.encode(request.password()));
        user = userRepository.save(user);

        return new AuthResponse("dummy", userMapper.toUserProfileResponse(user));
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        return null;
    }
}
