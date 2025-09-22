package com.example.trabalhoFeichas.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.trabalhoFeichas.dtos.auth.RegisterUserDTO;
import com.example.trabalhoFeichas.exceptions.custom.ResourceNotFoundException;
import com.example.trabalhoFeichas.models.User;
import com.example.trabalhoFeichas.repository.UserRepository;
import com.example.trabalhoFeichas.utils.PasswordEncoderUtil;

@Service
public class AuthService {

    @Autowired
    UserRepository userRepository;

    public User registerNewUser(RegisterUserDTO newUserData){
        User newUser = new User();
        newUser.setName(newUserData.getName());
        newUser.setEmail(newUserData.getEmail());
        newUser.setPassword(PasswordEncoderUtil.encodePassword(newUserData.getPassword()));

        return userRepository.save(newUser);
    }

    // UTILITARIOS
    public Optional<User> findUserByEmail(String email){
        return userRepository.findByEmail(email);
    }

    public User findUserById(Long id){
        return userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Usuario não encontrado!"));
    }

    public User saveOnDatabase(User user){
        return userRepository.save(user);
    }
}
