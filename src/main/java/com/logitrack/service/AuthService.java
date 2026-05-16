package com.logitrack.service;

import com.logitrack.entity.User;
import com.logitrack.repository.UserRepository;
import com.logitrack.security.JwtService;
import com.logitrack.security.TokenBlacklist;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AuthService {
    
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final TokenBlacklist tokenBlacklist;
    
    public Map<String, Object> login(String login, String password) {
        User user = userRepository.findByLogin(login)
            .orElseThrow(() -> new BadCredentialsException("Неверный логин или пароль"));
        
        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new BadCredentialsException("Неверный логин или пароль");
        }
        
        user.setStatus("online");
        userRepository.save(user);
        
        String token = jwtService.generateToken(user);
        
        Map<String, Object> response = new HashMap<>();
        response.put("user", convertToDto(user));
        response.put("token", token);
        
        return response;
    }
    
    public User getCurrentUser(String login) {
        return userRepository.findByLogin(login).orElse(null);
    }
    
    public void logout(String login, String token) {
        userRepository.findByLogin(login).ifPresent(user -> {
            user.setStatus("offline");
            userRepository.save(user);
        });
        
        // Добавляем токен в черный список
        if (token != null) {
            tokenBlacklist.add(token);
        }
    }
    
    private Map<String, Object> convertToDto(User user) {
        Map<String, Object> dto = new HashMap<>();
        dto.put("id", user.getId());
        dto.put("fullName", user.getFullName());
        dto.put("role", user.getRole().name());
        dto.put("status", user.getStatus());
        return dto;
    }
}
