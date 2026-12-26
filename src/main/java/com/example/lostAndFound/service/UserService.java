package com.example.lostAndFound.service;

import com.example.lostAndFound.dto.RegisterRequest;
import com.example.lostAndFound.dto.UserResponse;
import com.example.lostAndFound.entity.Role;
import com.example.lostAndFound.entity.User;
import com.example.lostAndFound.exception.DuplicateEmailException;
import com.example.lostAndFound.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class UserService {

    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponse register(RegisterRequest request){

        String email = request.getEmail().trim().toLowerCase(Locale.ROOT);
        if(userRepository.existsByEmail(email)){
            throw new DuplicateEmailException("The email is already registered : " + email);
        }

        User user = new User();

        user.setEmail(email);
        user.setName(request.getName().trim());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.USER);

        User savedUser = userRepository.save(user);

        return new  UserResponse(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail(),
                savedUser.getRole()
        );

    }
}
