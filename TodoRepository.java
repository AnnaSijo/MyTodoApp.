package com.example.MyTodoApp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.MyTodoApp.model.Todo;
import java.util.List;

public interface TodoRepository extends JpaRepository<Todo, Long> {
    List<Todo> findByUserId(Long userId);
}
