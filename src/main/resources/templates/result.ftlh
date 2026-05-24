<!DOCTYPE html>
<html lang="uk">
<head>
    <meta charset="UTF-8">
    <title>Результат операції</title>
</head>
<body>
<h1>Результат операції</h1>

<p>${message}</p>

<#if purchase??>
    <p>Користувач ID: ${purchase.userId}</p>
    <p>Напій ID: ${purchase.drinkId}</p>
    <p>Кількість: ${purchase.quantity}</p>
    <p>Сума: ${purchase.totalPrice} грн</p>
</#if>

<p><a href="/">На головну</a></p>
<p><a href="/purchase">Купити ще</a></p>
</body>
</html>