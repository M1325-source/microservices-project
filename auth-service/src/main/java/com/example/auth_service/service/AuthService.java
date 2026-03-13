package com.example.auth_service.service;


import com.example.auth_service.entity.User;
import com.example.auth_service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository repository;

    public User register(User user){
        return repository.save(user);
    }

    public User login(String username,String password){
        return repository.findByUsername(username).orElseThrow();
    }
}