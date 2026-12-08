
package com.example.todoapi.service;

import com.example.todoapi.dto.TodoRequest;
import com.example.todoapi.dto.TodoResponse;
import com.example.todoapi.entity.Todo;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TodoService {

    private final Map<Long, Todo> todos = new HashMap<>();
    private final AtomicLong idCounter = new AtomicLong(0);

    // Create a new Todo
    public TodoResponse createTodo(TodoRequest request) {
        Long id = idCounter.incrementAndGet();

        Todo todo = new Todo(
                id,
                request.getTitle(),
                request.getDescription(),
                false
        );

        todos.put(id, todo);
        return convertToResponse(todo);
    }

    // Get all Todos
    public List<TodoResponse> getAllTodos() {
        List<TodoResponse> result = new ArrayList<>();

        for (Todo todo : todos.values()) {
            result.add(convertToResponse(todo));
        }

        return result;
    }

    // Get Todo by ID
    public TodoResponse getTodoById(Long id) {
        Todo todo = todos.get(id);

        if (todo == null) {
            return null;
        }

        return convertToResponse(todo);
    }

    // Update an existing Todo
    public TodoResponse updateTodo(Long id, TodoRequest request) {
        Todo todo = todos.get(id);

        if (todo == null) {
            return null;
        }

        todo.setTitle(request.getTitle());
        todo.setDescription(request.getDescription());

        return convertToResponse(todo);
    }

    // Delete Todo by ID
    public boolean deleteTodo(Long id) {
        return todos.remove(id) != null;
    }

    // Mark Todo as completed
    public TodoResponse markCompleted(Long id) {
        Todo todo = todos.get(id);

        if (todo == null) {
            return null;
        }

        todo.setCompleted(true);
        return convertToResponse(todo);
    }

    // Convert Entity into Response DTO
    private TodoResponse convertToResponse(Todo todo) {
        return new TodoResponse(
                todo.getId(),
                todo.getTitle(),
                todo.getDescription(),
                todo.isCompleted()
        );
    }
}
