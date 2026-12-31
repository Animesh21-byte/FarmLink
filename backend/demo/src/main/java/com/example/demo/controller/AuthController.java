package com.example.demo.controller;

import com.example.demo.config.SecurityConfig;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.dto.AuthResponseDTO;
import com.example.demo.dto.LoginRequestDTO;
import com.example.demo.dto.RegisterRequestDTO;
import com.example.demo.entity.CustomUserDetails;
import com.example.demo.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/auth")
@CrossOrigin(
    origins = {
        "http://localhost:5500",
        "http://127.0.0.1:5500",
        "https://farmlink-frontend-sigma.vercel.app"
    },
    allowCredentials = "true"
)
public class AuthController {

    private final SecurityContextRepository securityContextRepository;
    private final SecurityConfig securityConfig;
    private AuthService authService;
    private AuthenticationManager authenticationManager;

    AuthController(AuthService authService,AuthenticationManager authenticationManager, SecurityConfig securityConfig, SecurityContextRepository securityContextRepository){
        this.authService = authService;
        this.authenticationManager = authenticationManager;
        this.securityConfig = securityConfig;
        this.securityContextRepository = securityContextRepository;
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody RegisterRequestDTO registerRequestDTO) {
        authService.register(registerRequestDTO);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(
        @RequestBody LoginRequestDTO requestDTO,
        HttpServletRequest servletRequest,
        HttpServletResponse servletResponse
    ){
        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(requestDTO.username(),requestDTO.password())
        );

        CustomUserDetails userDetails = (CustomUserDetails)authentication.getPrincipal();

        SecurityContext securityContext = SecurityContextHolder.createEmptyContext();

        securityContext.setAuthentication(authentication);
        SecurityContextHolder.setContext(securityContext);

        securityContextRepository.saveContext(
            securityContext, 
            servletRequest,
            servletResponse
        );

        return ResponseEntity.ok(
            new AuthResponseDTO(userDetails.getUsername(), userDetails.getRole())
        );
    }

    @GetMapping("/me")
    public ResponseEntity<?> getCurrentUser(Authentication authentication){
        if(authentication == null || !authentication.isAuthenticated() || authentication instanceof AnonymousAuthenticationToken){
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body("User is unauthenticated");
        }

        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        return ResponseEntity.ok(
            new AuthResponseDTO(userDetails.getUsername(), userDetails.getRole())
        );
    }
}
