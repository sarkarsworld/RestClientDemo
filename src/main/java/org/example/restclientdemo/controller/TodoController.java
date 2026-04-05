package org.example.restclientdemo.controller;

import org.example.restclientdemo.models.Todo;
import org.example.restclientdemo.service.TodoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/todos")
public class TodoController {

    private TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    @GetMapping("/{id}")
    public Todo getTodo(@PathVariable int id){
        return todoService.getTodo(id);
    }

    @GetMapping("/")
    public List<Todo> getAllTodos() {
        return todoService.getAllTodos();
    }

    @PostMapping("/")
    public Todo createTodo(@RequestBody Todo todo){
        return todoService.createTodo(todo);
    }
}
