package com.example.floriantrial.Service;


import com.example.floriantrial.Entity.User;

public interface UserService {
    User register(User user);
    User login(String email, String password);
}