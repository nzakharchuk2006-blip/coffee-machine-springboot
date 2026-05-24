<!DOCTYPE html>
<html lang="uk">
<head>
    <meta charset="UTF-8">
    <title>Купівля напою</title>
</head>
<body>
<h1>Купівля напою</h1>

<p><a href="/">На головну</a></p>

<form action="/purchase" method="post">
    <p>
        Користувач:
        <select name="userId">
            <#list users as item>
                <option value="${(item.id)!}">
                    ${(item.fullName)!} (${(item.email)!})
                </option>
            </#list>
        </select>
    </p>

    <p>
        Напій:
        <select name="drinkId">
            <#list drinks as drink>
                <option value="${(drink.id)!}">
                    ${(drink.name)!} — ${(drink.price)!} грн, порцій: ${(drink.portions)!}
                </option>
            </#list>
        </select>
    </p>

    <p>
        Кількість:
        <input type="number" name="quantity" value="1" min="1">
    </p>

    <button type="submit">Купити</button>
</form>

</body>
</html>