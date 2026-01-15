package com.auth.auth_service.Service;

import com.auth.auth_service.DTOs.AuthRequest;
import com.auth.auth_service.DTOs.AuthResponse;
import com.auth.auth_service.DTOs.LoginRequest;

public interface AuthService {
    AuthResponse login(LoginRequest request);
    void signup(AuthRequest request);
}
