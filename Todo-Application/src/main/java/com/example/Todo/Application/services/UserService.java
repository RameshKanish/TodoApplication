package com.example.Todo.Application.services;

import com.example.Todo.Application.dtos.UserRequestDto;
import com.example.Todo.Application.models.User;
import org.springframework.stereotype.Service;

import java.util.List;

public interface UserService {
    public User createUser(UserRequestDto user);
    List<User> getAllUsers();
    User getOneUser(Long id);
    User udpateUser(User user , Long id);
    User deleteUSer(Long id);
}