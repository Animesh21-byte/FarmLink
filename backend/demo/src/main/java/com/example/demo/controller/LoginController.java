package com.example.demo.controller;

import java.util.Optional;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.entity.User;
import com.example.demo.service.UserService;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/login")
@CrossOrigin(origins = "*")
public class LoginController{
    @Autowired 
    private UserService userService;

    @PostMapping    
    public ResponseEntity<Map<String, String>> getUser(@RequestBody User user) {
        Optional<User> fetchedUser =  userService.getUserByEmail(user.getEmail());
        if (fetchedUser.isEmpty()
                || !fetchedUser.get().getPassword().equals(user.getPassword())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        return ResponseEntity.ok(Map.of(
            "role", fetchedUser.get().getRole().name(),
            "email", fetchedUser.get().getEmail()
        ));
    }
}
