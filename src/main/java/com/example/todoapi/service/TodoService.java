package com.example.todoapi.service;

import java.util.Set;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.example.todoapi.dto.TodoRequest;
import com.example.todoapi.dto.TodoResponse;
import com.example.todoapi.entity.Todo;
import com.example.todoapi.repository.TodoRepository;
import com.example.todoapi.specification.TodoSpecification;

@Service
public class TodoService {
    private static final Set<String> ALLOWED_SORT_FIELDS =
            Set.of("id", "title", "description", "completed", "createdAt");

    private final TodoRepository todoRepository;

    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    public Page<TodoResponse> getTodos(int page, int size, String sortBy, String direction, String search) {
        int safePage = Math.max(page, 0);
        int safeSize = Math.min(Math.max(size, 1), 100);

        String safeSortBy = ALLOWED_SORT_FIELDS.contains(sortBy) ? sortBy : "id";
        Sort.Direction sortDirection = "desc".equalsIgnoreCase(direction)
                ? Sort.Direction.DESC : Sort.Direction.ASC;

        Pageable pageable = PageRequest.of(safePage, safeSize, Sort.by(sortDirection, safeSortBy));
        Specification<Todo> specification = TodoSpecification.titleContains(search);

        return todoRepository.findAll(specification, pageable).map(TodoResponse::from);
    }

    public TodoResponse getTodoById(Long id) {
        return todoRepository.findById(id)
                .map(TodoResponse::from)
                .orElseThrow(() -> new TodoNotFoundException(id));
    }

    public TodoResponse createTodo(TodoRequest request) {
        Todo todo = new Todo(request.getTitle().trim(), request.getDescription(), request.isCompleted());
        return TodoResponse.from(todoRepository.save(todo));
    }

    public TodoResponse updateTodo(Long id, TodoRequest request) {
        Todo todo = todoRepository.findById(id).orElseThrow(() -> new TodoNotFoundException(id));
        todo.setTitle(request.getTitle().trim());
        todo.setDescription(request.getDescription());
        todo.setCompleted(request.isCompleted());
        return TodoResponse.from(todoRepository.save(todo));
    }

    public void deleteTodo(Long id) {
        Todo todo = todoRepository.findById(id).orElseThrow(() -> new TodoNotFoundException(id));
        todoRepository.delete(todo);
    }
}
