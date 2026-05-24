<!DOCTYPE html>
<html lang="uk">
<head>
    <meta charset="UTF-8">
    <title>Форма напою</title>
</head>
<body>
<h1>Форма напою</h1>

<form action="/drinks/save" method="post">
    <input type="hidden" name="id" value="${drink.id!}">
    <input type="hidden" name="machineId" value="${drink.machineId!1}">

    <p>
        Назва:
        <input type="text" name="name" value="${drink.name!}">
    </p>

    <p>
        Ціна:
        <input type="number" step="0.01" name="price" value="${drink.price!0}">
    </p>

    <p>
        Кількість порцій:
        <input type="number" name="portions" value="${drink.portions!0}">
    </p>

    <p>
        Опис:
        <input type="text" name="description" value="${drink.description!}">
    </p>

    <button type="submit">Зберегти</button>
</form>

<p><a href="/drinks">Назад</a></p>
</body>
</html>