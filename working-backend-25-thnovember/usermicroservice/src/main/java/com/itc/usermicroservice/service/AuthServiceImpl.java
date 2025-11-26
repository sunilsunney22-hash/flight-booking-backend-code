package com.itc.usermicroservice.service;

import com.itc.usermicroservice.exception.InvalidCredentialsException;
import com.itc.usermicroservice.exception.UserNotFoundException;
import com.itc.usermicroservice.model.User;
import com.itc.usermicroservice.repository.UserRepository;
import com.itc.usermicroservice.security.JwtUtil;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository repo;
    private final JwtUtil jwtUtil;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public AuthServiceImpl(UserRepository repo, JwtUtil jwtUtil) {
        this.repo = repo;
        this.jwtUtil = jwtUtil;
    }

    @Override
    public User register(User user) {
        user.setPassword(encoder.encode(user.getPassword()));
        return repo.save(user);
    }

    @Override
    public String login(String email, String password) {

        User user = repo.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        if (!encoder.matches(password, user.getPassword())) {
            throw new InvalidCredentialsException("Invalid credentials");
        }

        return jwtUtil.generateToken(user.getUserId(), user.getRole());
    }
}
