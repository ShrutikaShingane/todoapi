package com.example.todoapi.specification;

import org.springframework.data.jpa.domain.Specification;
import com.example.todoapi.entity.Todo;

public final class TodoSpecification {
    private TodoSpecification() {
    }

    public static Specification<Todo> titleContains(String search) {
        return (root, query, criteriaBuilder) -> {
            if (search == null || search.isBlank()) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.like(
                    criteriaBuilder.lower(root.get("title")),
                    "%" + search.trim().toLowerCase() + "%");
        };
    }
}
