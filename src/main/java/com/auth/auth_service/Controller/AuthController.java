package com.auth.auth_service.Controller;

import com.auth.auth_service.DTOs.AuthRequest;
import com.auth.auth_service.DTOs.AuthResponse;
import com.auth.auth_service.DTOs.LoginRequest;
import com.auth.auth_service.Service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request){
        AuthResponse response = authService.login(request);
        return ResponseEntity
                .status(HttpStatus.OK).body(response);
    }

    @PostMapping("/signup")
    public ResponseEntity<Void> signup(@RequestBody AuthRequest request){
        authService.signup(request);
        return ResponseEntity
                .status(HttpStatus.CREATED).build();
    }
}
