@param com.example.quiz.Quiz quiz
@param String token
<!doctype html>
<html lang="en">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Quiz complete · Maths Adventure</title>
    <link rel="stylesheet" href="/webjars/bootstrap/5.3.9/dist/css/bootstrap.min.css">
    <link rel="stylesheet" href="/css/styles.css">
</head>
<body>
<main class="container py-5">
    <div class="quiz-card mx-auto text-center">
        <p class="eyebrow">Quiz complete!</p>
        <h1>Great work! 🎉</h1>
        <p class="lead">You scored <strong>${quiz.getScore()} out of ${quiz.getTotal()}</strong> in Grade ${quiz.getGrade()} ${quiz.getSubject()}.</p>
        <p>You took ${quiz.getElapsedSeconds()} seconds.</p>
        <form action="/quiz/cancel" method="post">
            <input type="hidden" name="token" value="${token}">
            <button class="btn btn-primary btn-lg w-100" type="submit">Play again</button>
        </form>
    </div>
</main>
</body>
</html>
