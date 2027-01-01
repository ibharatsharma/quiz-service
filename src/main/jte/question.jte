@import com.vijayasharma.quiz.domain.Answer
@import com.vijayasharma.quiz.domain.Question

@param Question question

@template.template.default(
title = "Question",
content = @`
    <h3>${question.text()}</h3>

    <ul>
        @for(Answer answer : question.answers())
            <li>${answer.text()}</li>
        @endfor
    </ul>
`
)

