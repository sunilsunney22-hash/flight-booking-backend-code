package com.itc.usermicroservice.service;

import com.itc.usermicroservice.model.User;

public interface AuthService {

    User register(User user);

    String login(String email, String password);
}
