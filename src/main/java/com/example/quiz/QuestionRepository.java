package com.example.quiz;

import java.util.List;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class QuestionRepository {
    private final JdbcTemplate jdbc;

    public QuestionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Integer> grades() {
        return jdbc.queryForList("select distinct grade from question order by grade", Integer.class);
    }

    public List<String> subjects() {
        return jdbc.queryForList("select distinct subject from question order by subject", String.class);
    }

    public List<Question> questions(int grade, String subject) {
        return jdbc.query("select id, question_text, answer from question where grade = ? and subject = ? order by id",
                (rs, row) -> new Question(rs.getLong("id"), rs.getString("question_text"), rs.getInt("answer")),
                grade, subject);
    }
}
