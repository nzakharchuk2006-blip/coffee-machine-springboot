package org.example.coffeemachine.dao;

import org.example.coffeemachine.model.Account;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public class AccountDao {

    private final JdbcTemplate jdbcTemplate;

    private final RowMapper<Account> accountRowMapper = (rs, rowNum) -> new Account(
            rs.getLong("id"),
            rs.getLong("user_id"),
            rs.getString("card_number"),
            rs.getBigDecimal("balance"),
            rs.getBoolean("blocked")
    );

    public AccountDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Optional<Account> findByUserId(Long userId) {
        List<Account> accounts = jdbcTemplate.query(
                "SELECT * FROM accounts WHERE user_id = ?",
                accountRowMapper,
                userId
        );
        return accounts.stream().findFirst();
    }

    public void saveOrUpdateForUser(Long userId, String cardNumber, BigDecimal balance) {
        Optional<Account> account = findByUserId(userId);

        if (account.isPresent()) {
            jdbcTemplate.update("""
                    UPDATE accounts
                    SET card_number = ?, balance = ?
                    WHERE user_id = ?
                    """, cardNumber, balance, userId);
        } else {
            jdbcTemplate.update("""
                    INSERT INTO accounts(user_id, card_number, balance, blocked)
                    VALUES (?, ?, ?, ?)
                    """, userId, cardNumber, balance, false);
        }
    }

    public void updateBalance(Long accountId, BigDecimal balance) {
        jdbcTemplate.update(
                "UPDATE accounts SET balance = ? WHERE id = ?",
                balance,
                accountId
        );
    }
}