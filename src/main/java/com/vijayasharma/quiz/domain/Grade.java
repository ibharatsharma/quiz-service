package com.vijayasharma.quiz.domain;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table("grade")
public record Grade(
        @Id
        long id,
        String name
) {
}
