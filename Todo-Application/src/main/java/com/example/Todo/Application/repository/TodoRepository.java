package com.example.Todo.Application.repository;

import com.example.Todo.Application.models.Todos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TodoRepository extends JpaRepository<Todos , Long> {
}