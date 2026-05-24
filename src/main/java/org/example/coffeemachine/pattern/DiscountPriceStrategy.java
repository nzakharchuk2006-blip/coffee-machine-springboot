package org.example.coffeemachine.pattern;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DiscountPriceStrategy implements DrinkPriceStrategy {

    @Override
    public BigDecimal calculate(BigDecimal price, int quantity) {
        BigDecimal total = price.multiply(BigDecimal.valueOf(quantity));
        return total.multiply(BigDecimal.valueOf(0.90));
    }
}