package com.vijayasharma.quiz.domain;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("subject")
public record Subject(
        @Id
        long id,
        @Column("grade_id") long gradeId,
        String name
) {
}
