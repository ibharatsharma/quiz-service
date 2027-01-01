@import com.vijayasharma.quiz.domain.Answer
@import com.vijayasharma.quiz.domain.Question

@param Question question

@template.template.default(
title = "Question",
content = @`
    <section class="container py-4">

        <div class="card shadow-sm">
            <div class="card-body p-4">

                <h3 class="card-title mb-4">
                    ${question.text()}
                </h3>

                <form method="post" action="/questions/${question.id()}/answer">

                    <fieldset>
                        <legend class="fs-6 fw-semibold mb-3">
                            Choose the correct answer:
                        </legend>

                        @for(Answer answer : question.answers())
                            <div class="form-check border rounded-3 p-3 ps-5 mb-3">

                                <input
                                        class="form-check-input"
                                        type="radio"
                                        name="answerId"
                                        id="answer-${answer.id()}"
                                        value="${answer.id()}"
                                        required
                                >

                                <label
                                        class="form-check-label w-100"
                                        for="answer-${answer.id()}"
                                >
                                    ${answer.text()}
                                </label>

                            </div>
                        @endfor
                    </fieldset>

                    <button type="submit" class="btn btn-primary mt-3">
                        Submit Answer
                    </button>

                </form>

            </div>
        </div>

    </section>
`
)