package com.samuel_leong.todoapi.service;

import com.samuel_leong.todoapi.model.Todo;
import com.samuel_leong.todoapi.repository.TodoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TodoService {
    private final TodoRepository todoRepository;

    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    public List<Todo> getAllTodos() {
        return todoRepository.findAll();
    }

    public Optional<Todo> getTodoById(Long id) {
        return todoRepository.findById(id);
    }

    public Todo createTodo(String title) {
        Todo todo = new Todo(title);
        return todoRepository.save(todo);
    }

    public Optional<Todo> toggleComplete(Long id) {
        Optional<Todo> optionalTodo = todoRepository.findById(id);

        if (optionalTodo.isEmpty()) {
            return Optional.empty();
        }

        Todo todo = optionalTodo.get();
        todo.setCompleted(true);
        Todo saved = todoRepository.save(todo);

        return Optional.of(saved);
    }

    public void deleteTodo(Long id) {
        todoRepository.deleteById(id);
    }
}
