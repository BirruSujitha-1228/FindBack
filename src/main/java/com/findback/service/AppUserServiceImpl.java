package com.findback.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.findback.dto.LoginRequest;
import com.findback.dto.RegisterRequest;
import com.findback.entity.AppUser;
import com.findback.repository.AppUserRepository;

@Service
public class AppUserServiceImpl implements AppUserService {

    @Autowired
    private AppUserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private JwtService jwtService;

    @Override
    public String registerUser(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            return "Email already registered";
        }

        AppUser user = new AppUser();

        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());

        user.setPassword(
                passwordEncoder.encode(request.getPassword())
        );

        user.setRole("USER");

        userRepository.save(user);

        return "Registration successful";
    }
    
    @Override
    public String loginUser(LoginRequest request) {

        AppUser user = userRepository.findByEmail(request.getEmail())
                .orElse(null);

        if (user == null) {
            return "Email not registered";
        }

        boolean passwordMatch = passwordEncoder.matches(
                request.getPassword(),
                user.getPassword()
        );

        if (!passwordMatch) {
            return "Invalid password";
        }

        return jwtService.generateToken(user.getEmail());
    }
}