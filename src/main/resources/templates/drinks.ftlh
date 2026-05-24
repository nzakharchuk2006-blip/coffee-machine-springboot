<!DOCTYPE html>
<html lang="uk">
<head>
    <meta charset="UTF-8">
    <title>Напої</title>
</head>
<body>
<h1>Список напоїв</h1>

<p><a href="/">На головну</a></p>
<p><a href="/drinks/new">Додати напій</a></p>

<table border="1" cellpadding="8">
    <tr>
        <th>ID</th>
        <th>Назва</th>
        <th>Ціна</th>
        <th>Порції</th>
        <th>Опис</th>
        <th>Дії</th>
    </tr>

    <#list drinks as drink>
        <tr>
            <td>${drink.id}</td>
            <td>${drink.name}</td>
            <td>${drink.price}</td>
            <td>${drink.portions}</td>
            <td>${drink.description!""}</td>
            <td>
                <a href="/drinks/edit/${drink.id}">Редагувати</a>
                |
                <a href="/drinks/delete/${drink.id}">Видалити</a>
            </td>
        </tr>
    </#list>
</table>
</body>
</html>