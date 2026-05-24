package org.example.coffeemachine.dao;

import org.example.coffeemachine.model.Drink;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

@Repository
public class DrinkDao {

    private final JdbcTemplate jdbcTemplate;

    private final RowMapper<Drink> drinkRowMapper = (rs, rowNum) -> new Drink(
            rs.getLong("id"),
            rs.getLong("machine_id"),
            rs.getString("name"),
            rs.getBigDecimal("price"),
            rs.getInt("portions"),
            rs.getString("description")
    );

    public DrinkDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Drink> findAll() {
        return jdbcTemplate.query("SELECT * FROM drinks ORDER BY id", drinkRowMapper);
    }

    public Optional<Drink> findById(Long id) {
        List<Drink> drinks = jdbcTemplate.query(
                "SELECT * FROM drinks WHERE id = ?",
                drinkRowMapper,
                id
        );
        return drinks.stream().findFirst();
    }

    public Long save(Drink drink) {
        if (drink.getId() == null) {
            KeyHolder keyHolder = new GeneratedKeyHolder();

            jdbcTemplate.update(connection -> {
                PreparedStatement ps = connection.prepareStatement("""
                        INSERT INTO drinks(machine_id, name, price, portions, description)
                        VALUES (?, ?, ?, ?, ?)
                        """, Statement.RETURN_GENERATED_KEYS);

                ps.setLong(1, drink.getMachineId());
                ps.setString(2, drink.getName());
                ps.setBigDecimal(3, drink.getPrice());
                ps.setInt(4, drink.getPortions());
                ps.setString(5, drink.getDescription());
                return ps;
            }, keyHolder);

            return keyHolder.getKey().longValue();
        }

        jdbcTemplate.update("""
                UPDATE drinks
                SET machine_id = ?, name = ?, price = ?, portions = ?, description = ?
                WHERE id = ?
                """,
                drink.getMachineId(),
                drink.getName(),
                drink.getPrice(),
                drink.getPortions(),
                drink.getDescription(),
                drink.getId()
        );

        return drink.getId();
    }

    public void deleteById(Long id) {
        jdbcTemplate.update("DELETE FROM drinks WHERE id = ?", id);
    }

    public void updatePortions(Long drinkId, int portions) {
        jdbcTemplate.update(
                "UPDATE drinks SET portions = ? WHERE id = ?",
                portions,
                drinkId
        );
    }
}