package com.samuel_leong.todoapi.controller;

import com.samuel_leong.todoapi.model.Todo;
import com.samuel_leong.todoapi.service.TodoService;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/todos")
public class TodoController {

    private final TodoService todoService;

    public record CreateTodoRequest(String title) {}

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    @GetMapping
    public List<Todo> getAllTodos() {
        return todoService.getAllTodos();
    }

    @PostMapping
    public Todo createTodo(@RequestBody CreateTodoRequest request) {
        return todoService.createTodo(request.title());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Todo> getTodoById(@PathVariable Long id) {
        Optional<Todo> optionalTodo = todoService.getTodoById(id);

        return optionalTodo.isPresent()
                ? ResponseEntity.ok(optionalTodo.get())
                : ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}/toggle")
    public ResponseEntity<Todo> toggleTodo(@PathVariable Long id) {
        Optional<Todo> optionalTodo = todoService.toggleComplete(id);

        return optionalTodo.isPresent()
                ? ResponseEntity.ok(optionalTodo.get())
                : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}/delete")
    public ResponseEntity<Void> deleteTodo(@PathVariable Long id) {
        todoService.deleteTodo(id);
        return ResponseEntity.noContent().build();
    }
}

