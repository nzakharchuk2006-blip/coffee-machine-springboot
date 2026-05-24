package org.example.coffeemachine.service;

import org.example.coffeemachine.dao.DrinkDao;
import org.example.coffeemachine.model.Drink;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DrinkService {

    private final DrinkDao drinkDao;

    public DrinkService(DrinkDao drinkDao) {
        this.drinkDao = drinkDao;
    }

    public List<Drink> findAll() {
        return drinkDao.findAll();
    }

    public Drink findById(Long id) {
        return drinkDao.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Напій не знайдено"));
    }

    public void save(Drink drink) {
        drinkDao.save(drink);
    }

    public void deleteById(Long id) {
        drinkDao.deleteById(id);
    }
}