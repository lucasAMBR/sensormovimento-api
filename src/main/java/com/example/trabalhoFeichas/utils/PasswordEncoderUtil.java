package com.example.trabalhoFeichas.utils;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

public class PasswordEncoderUtil {
    
    private static PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    public static String encodePassword(String password){
        return passwordEncoder().encode(password);
    }

    public static Boolean verifyPasswordMatch(String encodedPassword, String rawPassword){
        return passwordEncoder().matches(rawPassword, encodedPassword);
    }
}
