@param com.example.quiz.Quiz quiz
@param String token
@param boolean error
<!doctype html>
<html lang="en">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Quiz · Maths Adventure</title>
    <link rel="stylesheet" href="/webjars/bootstrap/5.3.9/dist/css/bootstrap.min.css">
    <link rel="stylesheet" href="/css/styles.css">
    <script src="/js/timer.js" defer></script>
</head>
<body>
<main class="container py-5">
    <div class="quiz-card mx-auto">
        <p class="eyebrow">Grade ${quiz.getGrade()} · ${quiz.getSubject()}</p>
        <div class="d-flex flex-wrap justify-content-between gap-2 stats">
            <span>⭐ Score: ${quiz.getScore()} / ${quiz.getAnswered()}</span>
            <span>⏱ Time: <span id="timer" data-seconds="${quiz.getElapsedSeconds()}">${quiz.getElapsedSeconds()}s</span></span>
        </div>
        <div class="d-flex justify-content-between mt-4 mb-2">
            <span>Question ${quiz.getAnswered() + 1} of ${quiz.getTotal()}</span>
            <span>${quiz.getAnswered() * 100 / quiz.getTotal()}% complete</span>
        </div>
        <div class="progress" role="progressbar" aria-label="Quiz progress" aria-valuenow="${quiz.getAnswered()}" aria-valuemin="0" aria-valuemax="${quiz.getTotal()}">
            <div class="progress-bar" style="width: ${quiz.getAnswered() * 100 / quiz.getTotal()}%"></div>
        </div>
        @if(error)
            <div class="alert alert-warning mt-4" role="alert">Please enter a whole number.</div>
        @endif
        <form action="/quiz/answer" method="post" class="mt-4">
            <input type="hidden" name="token" value="${token}">
            <input type="hidden" name="questionToken" value="${quiz.getQuestionToken()}">
            <label class="question mb-3" for="answer">${quiz.getQuestionText()}</label>
            <input class="form-control form-control-lg mb-4" type="number" step="1" id="answer" name="answer" required autofocus>
            <button class="btn btn-primary btn-lg w-100" type="submit">Next →</button>
        </form>
        <form action="/quiz/cancel" method="post" class="mt-3">
            <input type="hidden" name="token" value="${token}">
            <button class="btn btn-outline-secondary w-100" type="submit">Cancel quiz</button>
        </form>
    </div>
</main>
</body>
</html>
