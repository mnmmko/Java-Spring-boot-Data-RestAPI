package com.example.spring.data.controller;

import com.example.spring.data.model.dto.UserDto.LoginDto;
import com.example.spring.data.model.dto.UserDto.RegisterDto;
import com.example.spring.data.model.entity.User.User;
import com.example.spring.data.sevices.JWTService;
import com.example.spring.data.sevices.MyUserDetailsService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final MyUserDetailsService userDetailsService;
    private final AuthenticationManager authManager;
    private final JWTService jwtService;

    @PostMapping("/register")
    public Map<String, String> register(@RequestBody RegisterDto dto) {
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setFirstname(dto.getFirstname());
        user.setLastname(dto.getLastname());
        user.setPassword(dto.getPassword());
        user.setRole("USER");

        userDetailsService.registerUser(user);

        Map<String, String> response = new HashMap<>();
        response.put("firstname", user.getFirstname());
        response.put("lastname", user.getLastname());
        response.put("username", user.getUsername());
        response.put("message", "Register successfully");

        return response;
    }


    @PostMapping("/login")
    public Map<String, String> login(@RequestBody LoginDto dto) {

        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(dto.getUsername(), dto.getPassword())
        );


        String token = jwtService.generateToken(dto.getUsername());


        Map<String, String> response = new HashMap<>();
        response.put("username", dto.getUsername());
        response.put("access_token", token);


        return response;
    }
}


