package com.example.trabalhoFeichas.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.trabalhoFeichas.exceptions.custom.IncorrectLoginException;

import com.example.trabalhoFeichas.dtos.auth.LoginRequestDTO;
import com.example.trabalhoFeichas.dtos.auth.LoginResponse;
import com.example.trabalhoFeichas.dtos.auth.RegisterUserDTO;
import com.example.trabalhoFeichas.dtos.response.ApiResponse;
import com.example.trabalhoFeichas.models.User;
import com.example.trabalhoFeichas.security.JwtService;
import com.example.trabalhoFeichas.services.AuthService;
import com.example.trabalhoFeichas.utils.PasswordEncoderUtil;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    
    @Autowired
    AuthService authService;

    @Autowired
    JwtService jwtService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<User>> registerNewUser(@RequestBody RegisterUserDTO userData){
        return ResponseEntity.ok().body(ApiResponse.success("Usuario cadastrado com sucesso!", authService.registerNewUser(userData)));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> authenticateUser(@RequestBody LoginRequestDTO loginData){
        User user = authService.findUserByEmail(loginData.getEmail()).orElseThrow(() -> new IncorrectLoginException("Email e/ou Senha Incorretos"));

        if(!PasswordEncoderUtil.verifyPasswordMatch(user.getPassword(), loginData.getPassword())){
            throw new IncorrectLoginException("Email e/ou Senha Incorretos");
        }

        String token = jwtService.generateToken(user);

        return ResponseEntity.ok().body(ApiResponse.success(
            "Login realizado com sucesso", 
            new LoginResponse(user, token)
        ));
    }
}
