package org.example.coffeemachine.service;

import org.example.coffeemachine.dao.AccountDao;
import org.example.coffeemachine.dao.UserDao;
import org.example.coffeemachine.model.Account;
import org.example.coffeemachine.model.User;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserDao userDao;
    private final AccountDao accountDao;

    public UserService(UserDao userDao, AccountDao accountDao) {
        this.userDao = userDao;
        this.accountDao = accountDao;
    }

    public List<User> findAll() {
        return userDao.findAll();
    }

    public User findById(Long id) {
        return userDao.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Користувача не знайдено"));
    }

    public Optional<Account> findAccountByUserId(Long userId) {
        return accountDao.findByUserId(userId);
    }

    public void saveUserWithAccount(User user, String cardNumber, BigDecimal balance) {
        Long userId = userDao.save(user);
        accountDao.saveOrUpdateForUser(userId, cardNumber, balance);
    }

    public void deleteById(Long id) {
        userDao.deleteById(id);
    }
}