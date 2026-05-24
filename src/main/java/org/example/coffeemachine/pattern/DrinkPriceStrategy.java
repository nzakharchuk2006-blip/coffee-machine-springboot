package org.example.coffeemachine.pattern;

import java.math.BigDecimal;

public interface DrinkPriceStrategy {

    BigDecimal calculate(BigDecimal price, int quantity);
}