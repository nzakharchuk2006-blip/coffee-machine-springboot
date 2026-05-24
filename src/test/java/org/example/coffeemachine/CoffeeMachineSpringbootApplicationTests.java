package org.example.coffeemachine;

import org.example.coffeemachine.model.Drink;
import org.example.coffeemachine.pattern.DefaultPriceStrategy;
import org.example.coffeemachine.pattern.DiscountPriceStrategy;
import org.example.coffeemachine.service.DrinkService;
import org.example.coffeemachine.service.PurchaseService;
import org.example.coffeemachine.service.UserService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;

@SpringBootTest
class CoffeeMachineSpringbootApplicationTests {

    @Autowired
    private DrinkService drinkService;

    @Autowired
    private UserService userService;

    @Autowired
    private PurchaseService purchaseService;

    @Test
    void contextLoads() {
        Assertions.assertNotNull(drinkService);
        Assertions.assertNotNull(userService);
        Assertions.assertNotNull(purchaseService);
    }

    @Test
    void shouldCalculateDefaultPrice() {
        DefaultPriceStrategy strategy = new DefaultPriceStrategy();

        BigDecimal result = strategy.calculate(new BigDecimal("50.00"), 1);

        Assertions.assertEquals(new BigDecimal("50.00"), result);
    }

    @Test
    void shouldCalculateDiscountPrice() {
        DiscountPriceStrategy strategy = new DiscountPriceStrategy();

        BigDecimal result = strategy.calculate(new BigDecimal("50.00"), 2);

        Assertions.assertEquals(new BigDecimal("90.000"), result);
    }

    @Test
    void shouldReturnDrinksFromDatabase() {
        Assertions.assertFalse(drinkService.findAll().isEmpty());
    }

    @Test
    void shouldBuyDrink() {
        Long userId = userService.findAll().get(0).getId();

        Drink drink = drinkService.findAll()
                .stream()
                .filter(item -> item.getPortions() > 0)
                .findFirst()
                .orElseThrow();

        Assertions.assertDoesNotThrow(() ->
                purchaseService.buyDrink(userId, drink.getId(), 1)
        );
    }
}