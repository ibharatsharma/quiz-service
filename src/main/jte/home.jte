@import com.vijayasharma.quiz.domain.Grade
@import java.util.List

@param List<Grade> grades

@template.template.default(
title = "Home",
content = @`
    <h1>Welcome to Quiz Service</h1>

    <p>Create and manage questions for students.</p>

    <a href="/grades" class="btn btn-primary">
        View Grades
    </a>

    <ul>

        @for(Grade grade : grades)
            <li>${grade.name()}</li>
        @endfor
    </ul>
`
)

