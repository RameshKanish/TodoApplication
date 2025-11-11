package com.example.Todo.Application.controller;


import com.example.Todo.Application.dtos.UserRequestDto;
import com.example.Todo.Application.models.User;
import com.example.Todo.Application.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user")
@Controller("*")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/createUser")
    public User createUer(@RequestBody UserRequestDto user){
        return userService.createUser(user);
    }
}