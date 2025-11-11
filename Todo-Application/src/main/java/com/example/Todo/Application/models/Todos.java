package com.example.Todo.Application.models;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Todos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private boolean isCompleted = Boolean.FALSE;


    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}