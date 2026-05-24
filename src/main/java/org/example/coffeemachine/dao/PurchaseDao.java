package org.example.coffeemachine.dao;

import org.example.coffeemachine.model.Purchase;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PurchaseDao {

    private final JdbcTemplate jdbcTemplate;

    private final RowMapper<Purchase> purchaseRowMapper = (rs, rowNum) -> new Purchase(
            rs.getLong("id"),
            rs.getLong("user_id"),
            rs.getLong("drink_id"),
            rs.getInt("quantity"),
            rs.getBigDecimal("total_price"),
            rs.getTimestamp("created_at").toLocalDateTime()
    );

    public PurchaseDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void save(Purchase purchase) {
        jdbcTemplate.update("""
                INSERT INTO purchases(user_id, drink_id, quantity, total_price)
                VALUES (?, ?, ?, ?)
                """,
                purchase.getUserId(),
                purchase.getDrinkId(),
                purchase.getQuantity(),
                purchase.getTotalPrice()
        );
    }

    public List<Purchase> findAll() {
        return jdbcTemplate.query(
                "SELECT * FROM purchases ORDER BY created_at DESC",
                purchaseRowMapper
        );
    }
}