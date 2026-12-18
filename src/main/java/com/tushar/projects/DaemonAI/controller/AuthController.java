package com.tushar.projects.DaemonAI.controller;

import com.tushar.projects.DaemonAI.dto.auth.AuthResponse;
import com.tushar.projects.DaemonAI.dto.auth.LoginRequest;
import com.tushar.projects.DaemonAI.dto.auth.SignupRequest;
import com.tushar.projects.DaemonAI.dto.auth.UserProfileResponse;
import com.tushar.projects.DaemonAI.service.AuthService;
import com.tushar.projects.DaemonAI.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    private final UserService userService;

    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> signup(@RequestBody @Valid SignupRequest request){
        return ResponseEntity.ok(authService.signup(request));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody @Valid LoginRequest request){
        return ResponseEntity.ok(authService.login(request));
    }

    @GetMapping("/me")
    public ResponseEntity<UserProfileResponse> getProfile(){
        Long userId = 1L;
        return ResponseEntity.ok(userService.getProfile(userId));
    }
}
