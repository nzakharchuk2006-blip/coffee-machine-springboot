<!DOCTYPE html>
<html lang="uk">
<head>
    <meta charset="UTF-8">
    <title>Список користувачів</title>
</head>
<body>
<h1>Список користувачів</h1>

<p><a href="/">На головну</a></p>
<p><a href="/users/new">Додати користувача</a></p>

<table border="1" cellpadding="8">
    <tr>
        <th>ID</th>
        <th>ПІБ</th>
        <th>Email</th>
        <th>Телефон</th>
        <th>Дії</th>
    </tr>

    <#list users as item>
        <tr>
            <td>${(item.id)!}</td>
            <td>${(item.fullName)!}</td>
            <td>${(item.email)!}</td>
            <td>${(item.phoneNumber)!}</td>
            <td>
                <a href="/users/edit/${(item.id)!}">Редагувати</a>
                |
                <a href="/users/delete/${(item.id)!}">Видалити</a>
            </td>
        </tr>
    </#list>
</table>

</body>
</html>