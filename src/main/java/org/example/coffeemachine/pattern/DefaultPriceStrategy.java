package org.example.coffeemachine.pattern;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DefaultPriceStrategy implements DrinkPriceStrategy {

    @Override
    public BigDecimal calculate(BigDecimal price, int quantity) {
        return price.multiply(BigDecimal.valueOf(quantity));
    }
}