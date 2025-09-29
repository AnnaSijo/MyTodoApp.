package com.example.MyTodoApp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.example.MyTodoApp.model.Todo;
import com.example.MyTodoApp.model.User;
import com.example.MyTodoApp.service.TodoService;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;

@Controller
public class TodoController {

    @Autowired
    private TodoService todoService;

    @GetMapping("/todos")
    public String todosPage(HttpSession session, Model model) {
        User user = (User) session.getAttribute("loggedInUser");
        if(user == null) return "redirect:/";
        model.addAttribute("todos", todoService.getTodosByUserId(user.getId()));
        return "todos";
    }

    @PostMapping("/todos")
    public String addTodo(@RequestParam String task, HttpSession session) {
        User user = (User) session.getAttribute("loggedInUser");
        if(user == null) return "redirect:/";
        Todo todo = new Todo();
        todo.setTask(task);
        todo.setUser(user);
        todoService.saveTodo(todo);
        return "redirect:/todos";
    }
}
