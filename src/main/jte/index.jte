@param java.util.List<Integer> grades
@param java.util.List<String> subjects
@param String token
@param boolean error
<!doctype html>
<html lang="en">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Maths Adventure</title>
    <link rel="stylesheet" href="/webjars/bootstrap/5.3.9/dist/css/bootstrap.min.css">
    <link rel="stylesheet" href="/css/styles.css">
</head>
<body>
<main class="container py-5">
    <div class="quiz-card mx-auto">
        <p class="eyebrow">Ready, set, learn!</p>
        <h1>Maths Adventure <span aria-hidden="true">⭐</span></h1>
        <p class="lead">Pick your grade and a subject to start your quiz.</p>
        @if(error)
            <div class="alert alert-warning" role="alert">There are no questions for that choice yet. Please try another.</div>
        @endif
        <form action="/quiz/start" method="post">
            <input type="hidden" name="token" value="${token}">
            <div class="mb-3">
                <label class="form-label" for="grade">Your grade</label>
                <select class="form-select form-select-lg" id="grade" name="grade" required>
                    @for(var grade : grades)
                        <option value="${grade}">Grade ${grade}</option>
                    @endfor
                </select>
            </div>
            <div class="mb-4">
                <label class="form-label" for="subject">Your subject</label>
                <select class="form-select form-select-lg" id="subject" name="subject" required>
                    @for(var subject : subjects)
                        <option value="${subject}">${subject}</option>
                    @endfor
                </select>
            </div>
            <button class="btn btn-primary btn-lg w-100" type="submit">Start quiz 🚀</button>
        </form>
    </div>
</main>
</body>
</html>
