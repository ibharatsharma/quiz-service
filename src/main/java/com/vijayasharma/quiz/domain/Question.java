package com.vijayasharma.quiz.domain;


import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.MappedCollection;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;
import java.util.List;

@Table("question")
public record Question(
        @Id
        Long id,
        String text,
        Long questionLevelId,
        Boolean isDeleted,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        LocalDateTime deletedAt,
        @MappedCollection(
                idColumn = "question_id",
                keyColumn = "answer_order"
        )
        List<Answer> answers

) {
}