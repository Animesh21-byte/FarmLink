package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.security.web.context.SecurityContextRepository;

import com.example.demo.service.CustomUserDetailService;
import jakarta.servlet.DispatcherType;

@Configuration
public class SecurityConfig {
    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider(
        CustomUserDetailService userDetailService,
        PasswordEncoder passwordEncoder
    ){
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailService);
        provider.setPasswordEncoder(passwordEncoder);
        return provider;
    }

    @Bean
    public AuthenticationManager authenticationManager(
            DaoAuthenticationProvider authenticationProvider) {

        return new ProviderManager(authenticationProvider);
    }

    @Bean
    public SecurityContextRepository securityContextRepository(){
        return new HttpSessionSecurityContextRepository();
    }

    @Bean 
    public SecurityFilterChain securityFilterChain(
        HttpSecurity httpSecurity,
        DaoAuthenticationProvider provider,
        SecurityContextRepository contextRepository
    ){
        return httpSecurity
                .csrf(csrf->csrf.disable())
                .cors(Customizer.withDefaults())
                .authenticationProvider(provider)
                .securityContext(context->
                    context.securityContextRepository(contextRepository)
                )
                .sessionManagement(session->
                    session.sessionCreationPolicy(
                        SessionCreationPolicy.IF_REQUIRED
                    )
                )
                .authorizeHttpRequests(auth->
                    auth.dispatcherTypeMatchers(DispatcherType.ERROR).permitAll()
                        .requestMatchers("/auth/login","/auth/register","/health-check").permitAll()
                        /* .requestMatchers("/api/buyer/**").hasRole("BUYER") */
                        /* .requestMatchers("/api/seller/**").hasRole("SELLER") */
                        .anyRequest().authenticated()
                )
                .build();
    }
}
