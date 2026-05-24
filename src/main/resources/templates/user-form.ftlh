<!DOCTYPE html>
<html lang="uk">
<head>
    <meta charset="UTF-8">
    <title>Форма користувача</title>
</head>
<body>
<h1>Форма користувача</h1>

<p><a href="/users">Назад до списку</a></p>
<p><a href="/">На головну</a></p>

<form action="/users/save" method="post">
    <input type="hidden" name="id" value="${(user.id)!}">

    <p>
        ПІБ:
        <input type="text" name="fullName" value="${(user.fullName)!}">
    </p>

    <p>
        Email:
        <input type="email" name="email" value="${(user.email)!}">
    </p>

    <p>
        Телефон:
        <input type="text" name="phoneNumber" value="${(user.phoneNumber)!}">
    </p>

    <p>
        Номер рахунку:
        <input type="text" name="cardNumber" value="${cardNumber!}">
    </p>

    <p>
        Баланс:
        <input type="number" step="0.01" name="balance" value="${balance!100}">
    </p>

    <button type="submit">Зберегти</button>
</form>

</body>
</html>