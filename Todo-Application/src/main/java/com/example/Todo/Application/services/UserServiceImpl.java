package com.example.Todo.Application.services;

import com.example.Todo.Application.dtos.UserRequestDto;
import com.example.Todo.Application.models.User;
import com.example.Todo.Application.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements   UserService {

    @Autowired
    private UserRepository userRepository;
    @Override
    public User createUser(UserRequestDto user) {
        if(user != null){
            System.out.println(user.getEmail());
            User u = new User();
            u.setName(user.getName());
            u.setEmail(user.getEmail());
            u.setPassword(user.getPassword());
            return userRepository.save(u);
        }
        return null;
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User getOneUser(Long id) {
        return null;
    }

    @Override
    public User udpateUser(User user, Long id) {
        return null;
    }

    @Override
    public User deleteUSer(Long id) {
        return null;
    }
}
