package org.example.security_boot.service;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.security_boot.dto.AuthRequest;
import org.example.security_boot.dto.AuthResponse;
import org.springframework.stereotype.Service;


public interface AuthService {
    AuthResponse login(AuthRequest request, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse);
}