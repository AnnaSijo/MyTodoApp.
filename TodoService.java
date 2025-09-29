package com.example.MyTodoApp.service;

import org.springframework.stereotype.Service;
import com.example.MyTodoApp.model.Todo;
import com.example.MyTodoApp.repository.TodoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

@Service
public class TodoService {

    @Autowired
    private TodoRepository todoRepository;

    public List<Todo> getTodosByUserId(Long userId) {
        return todoRepository.findByUserId(userId);
    }

    public Todo saveTodo(Todo todo) {
        return todoRepository.save(todo);
    }
}
