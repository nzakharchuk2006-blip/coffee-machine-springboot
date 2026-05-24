package org.example.coffeemachine.service;

import org.example.coffeemachine.dao.AccountDao;
import org.example.coffeemachine.dao.DrinkDao;
import org.example.coffeemachine.dao.PurchaseDao;
import org.example.coffeemachine.model.Account;
import org.example.coffeemachine.model.Drink;
import org.example.coffeemachine.model.Purchase;
import org.example.coffeemachine.pattern.DefaultPriceStrategy;
import org.example.coffeemachine.pattern.DiscountPriceStrategy;
import org.example.coffeemachine.pattern.DrinkPriceStrategy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class PurchaseService {

    private final DrinkDao drinkDao;
    private final AccountDao accountDao;
    private final PurchaseDao purchaseDao;
    private final DefaultPriceStrategy defaultPriceStrategy;
    private final DiscountPriceStrategy discountPriceStrategy;

    public PurchaseService(DrinkDao drinkDao,
                           AccountDao accountDao,
                           PurchaseDao purchaseDao,
                           DefaultPriceStrategy defaultPriceStrategy,
                           DiscountPriceStrategy discountPriceStrategy) {
        this.drinkDao = drinkDao;
        this.accountDao = accountDao;
        this.purchaseDao = purchaseDao;
        this.defaultPriceStrategy = defaultPriceStrategy;
        this.discountPriceStrategy = discountPriceStrategy;
    }

    @Transactional
    public Purchase buyDrink(Long userId, Long drinkId, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Кількість напоїв має бути більшою за 0");
        }

        Account account = accountDao.findByUserId(userId)
                .orElseThrow(() -> new IllegalArgumentException("Рахунок користувача не знайдено"));

        if (account.isBlocked()) {
            throw new IllegalArgumentException("Рахунок користувача заблокований");
        }

        Drink drink = drinkDao.findById(drinkId)
                .orElseThrow(() -> new IllegalArgumentException("Напій не знайдено"));

        if (drink.getPortions() < quantity) {
            throw new IllegalArgumentException("Недостатньо порцій напою");
        }

        DrinkPriceStrategy strategy = quantity >= 2
                ? discountPriceStrategy
                : defaultPriceStrategy;

        BigDecimal totalPrice = strategy.calculate(drink.getPrice(), quantity);

        if (account.getBalance().compareTo(totalPrice) < 0) {
            throw new IllegalArgumentException("Недостатньо коштів на рахунку");
        }

        accountDao.updateBalance(
                account.getId(),
                account.getBalance().subtract(totalPrice)
        );

        drinkDao.updatePortions(
                drink.getId(),
                drink.getPortions() - quantity
        );

        Purchase purchase = new Purchase();
        purchase.setUserId(userId);
        purchase.setDrinkId(drinkId);
        purchase.setQuantity(quantity);
        purchase.setTotalPrice(totalPrice);
        purchase.setCreatedAt(LocalDateTime.now());

        purchaseDao.save(purchase);

        return purchase;
    }
}