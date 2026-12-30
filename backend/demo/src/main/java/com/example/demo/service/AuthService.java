package com.example.demo.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.dto.RegisterRequestDTO;
import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;

@Service
public class AuthService {
    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public void register(RegisterRequestDTO registerRequestDTO){
        User user = new User();
        user.setEmail(registerRequestDTO.email());
        user.setName(registerRequestDTO.name());
        user.setPhone(registerRequestDTO.phone());
        user.setRole(registerRequestDTO.role());
        user.setPassword(
            passwordEncoder.encode(registerRequestDTO.password()
        ));
        userRepository.save(user);
    }
}
