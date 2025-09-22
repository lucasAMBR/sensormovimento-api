package com.example.trabalhoFeichas.dtos.auth;

import com.example.trabalhoFeichas.models.User;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class LoginResponse {
    private User userData;
    private String token;
}
