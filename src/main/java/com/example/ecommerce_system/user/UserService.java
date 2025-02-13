package com.example.ecommerce_system.user;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class UserService {
    private final UserRepo userRepo;
    private final PasswordEncoder bCryptPasswordEncoder;

    public Optional<User> getUserByName(String username){
        return userRepo.findUserByUsername(username);
    }
}
