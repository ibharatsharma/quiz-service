@param String title = "Quiz Service"
@param gg.jte.Content content

<html>
<head>
    <title>${title}</title>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="/css/styles.css">
    <link rel="stylesheet" href="/css/bootstrap.css">

</head>
<body>

    @template.fragments.header()
    <main class="container mt-4">
        ${content}
    </main>

    <footer class="text-center mt-5 py-3 bg-light">
        <p class="mb-0">Quiz Service</p>
    </footer>

<script src="bootstrap.js" defer></script>
<script src="/scripts.js" defer></script>
</body>

</html>