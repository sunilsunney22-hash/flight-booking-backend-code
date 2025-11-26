package com.itc.usermicroservice.controller;

import com.itc.usermicroservice.exception.UserNotFoundException;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.access.AccessDeniedException;

import com.itc.usermicroservice.model.User;
import com.itc.usermicroservice.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@CrossOrigin
public class UserController {

    private final UserRepository repo;

    public UserController(UserRepository repo) {
        this.repo = repo;
    }

    //  VIEW USER BASED ON ID (USER + ADMIN)
    @GetMapping("/{userId}")
    public User getUser(@PathVariable Long userId) {
        return repo.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found with ID: " + userId));
    }

    @PutMapping("/{userId}")
    public User updateUser(@PathVariable Long userId, @RequestBody User newUser) {

        // Logged-in user's ID retrieved from JWT
        Long loggedInUserId = Long.parseLong(
                SecurityContextHolder.getContext().getAuthentication().getPrincipal().toString()
        );

        // USER cannot modify another user's profile
        if (!loggedInUserId.equals(userId)) {
            throw new AccessDeniedException("You are not allowed to update another user's profile.");
        }

        User user = repo.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found with ID: " + userId));

        // Update name & phone
        if (newUser.getName() != null) user.setName(newUser.getName());
        if (newUser.getPhone() != null) user.setPhone(newUser.getPhone());

        // Update email (if not null)
        if (newUser.getEmail() != null && !newUser.getEmail().isBlank()) {
            user.setEmail(newUser.getEmail());
        }

        // Update password — encrypt using BCrypt
        if (newUser.getPassword() != null && !newUser.getPassword().isBlank()) {
            BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
            user.setPassword(encoder.encode(newUser.getPassword()));
        }

        return repo.save(user);
    }
}
