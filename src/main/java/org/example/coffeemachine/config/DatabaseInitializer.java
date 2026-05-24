package org.example.coffeemachine.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class DatabaseInitializer implements CommandLineRunner {

    private final JdbcTemplate jdbcTemplate;

    public DatabaseInitializer(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void run(String... args) {
        createTables();
        insertDemoData();
    }

    private void createTables() {
        jdbcTemplate.execute("""
                CREATE TABLE IF NOT EXISTS users (
                    id BIGINT PRIMARY KEY AUTO_INCREMENT,
                    full_name VARCHAR(100) NOT NULL,
                    email VARCHAR(100) NOT NULL UNIQUE,
                    phone_number VARCHAR(30)
                ) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci
                """);

        jdbcTemplate.execute("""
                CREATE TABLE IF NOT EXISTS accounts (
                    id BIGINT PRIMARY KEY AUTO_INCREMENT,
                    user_id BIGINT NOT NULL UNIQUE,
                    card_number VARCHAR(50) NOT NULL UNIQUE,
                    balance DECIMAL(10,2) NOT NULL,
                    blocked BOOLEAN NOT NULL DEFAULT FALSE,
                    CONSTRAINT fk_account_user
                    FOREIGN KEY (user_id) REFERENCES users(id)
                    ON DELETE CASCADE
                ) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci
                """);

        jdbcTemplate.execute("""
                CREATE TABLE IF NOT EXISTS coffee_machines (
                    id BIGINT PRIMARY KEY AUTO_INCREMENT,
                    location VARCHAR(150) NOT NULL,
                    serial_number VARCHAR(50) NOT NULL UNIQUE
                ) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci
                """);

        jdbcTemplate.execute("""
                CREATE TABLE IF NOT EXISTS drinks (
                    id BIGINT PRIMARY KEY AUTO_INCREMENT,
                    machine_id BIGINT NOT NULL,
                    name VARCHAR(100) NOT NULL,
                    price DECIMAL(10,2) NOT NULL,
                    portions INT NOT NULL,
                    description VARCHAR(255),
                    CONSTRAINT fk_drink_machine
                    FOREIGN KEY (machine_id) REFERENCES coffee_machines(id)
                    ON DELETE CASCADE
                ) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci
                """);

        jdbcTemplate.execute("""
                CREATE TABLE IF NOT EXISTS ingredients (
                    id BIGINT PRIMARY KEY AUTO_INCREMENT,
                    name VARCHAR(100) NOT NULL UNIQUE,
                    quantity DECIMAL(10,2) NOT NULL,
                    unit VARCHAR(20) NOT NULL
                ) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci
                """);

        jdbcTemplate.execute("""
                CREATE TABLE IF NOT EXISTS drink_ingredients (
                    id BIGINT PRIMARY KEY AUTO_INCREMENT,
                    drink_id BIGINT NOT NULL,
                    ingredient_id BIGINT NOT NULL,
                    CONSTRAINT fk_di_drink
                    FOREIGN KEY (drink_id) REFERENCES drinks(id)
                    ON DELETE CASCADE,
                    CONSTRAINT fk_di_ingredient
                    FOREIGN KEY (ingredient_id) REFERENCES ingredients(id)
                    ON DELETE CASCADE
                ) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci
                """);

        jdbcTemplate.execute("""
                CREATE TABLE IF NOT EXISTS purchases (
                    id BIGINT PRIMARY KEY AUTO_INCREMENT,
                    user_id BIGINT NOT NULL,
                    drink_id BIGINT NOT NULL,
                    quantity INT NOT NULL,
                    total_price DECIMAL(10,2) NOT NULL,
                    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                    CONSTRAINT fk_purchase_user
                    FOREIGN KEY (user_id) REFERENCES users(id)
                    ON DELETE CASCADE,
                    CONSTRAINT fk_purchase_drink
                    FOREIGN KEY (drink_id) REFERENCES drinks(id)
                    ON DELETE CASCADE
                ) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci
                """);
    }

    private void insertDemoData() {
        Integer machineCount = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM coffee_machines",
                Integer.class
        );

        if (machineCount != null && machineCount > 0) {
            return;
        }

        jdbcTemplate.update("""
                INSERT INTO coffee_machines(location, serial_number)
                VALUES (?, ?)
                """, "Хол університету", "CM-1001");

        Long machineId = jdbcTemplate.queryForObject(
                "SELECT id FROM coffee_machines WHERE serial_number = ?",
                Long.class,
                "CM-1001"
        );

        jdbcTemplate.update("""
                INSERT INTO drinks(machine_id, name, price, portions, description)
                VALUES (?, ?, ?, ?, ?)
                """, machineId, "Еспресо", 35.00, 10, "Міцна чорна кава");

        jdbcTemplate.update("""
                INSERT INTO drinks(machine_id, name, price, portions, description)
                VALUES (?, ?, ?, ?, ?)
                """, machineId, "Капучино", 55.00, 7, "Кава з молоком і пінкою");

        jdbcTemplate.update("""
                INSERT INTO drinks(machine_id, name, price, portions, description)
                VALUES (?, ?, ?, ?, ?)
                """, machineId, "Лате", 60.00, 5, "Молочна кава");

        jdbcTemplate.update("""
                INSERT INTO ingredients(name, quantity, unit)
                VALUES (?, ?, ?)
                """, "Кавові зерна", 1000.00, "г");

        jdbcTemplate.update("""
                INSERT INTO ingredients(name, quantity, unit)
                VALUES (?, ?, ?)
                """, "Молоко", 5.00, "л");

        jdbcTemplate.update("""
                INSERT INTO ingredients(name, quantity, unit)
                VALUES (?, ?, ?)
                """, "Цукор", 1000.00, "г");

        jdbcTemplate.update("""
                INSERT INTO users(full_name, email, phone_number)
                VALUES (?, ?, ?)
                """, "Анастасія Захарчук", "anastasiia@example.com", "+380000000000");

        Long userId = jdbcTemplate.queryForObject(
                "SELECT id FROM users WHERE email = ?",
                Long.class,
                "anastasiia@example.com"
        );

        jdbcTemplate.update("""
                INSERT INTO accounts(user_id, card_number, balance, blocked)
                VALUES (?, ?, ?, ?)
                """, userId, "ACC-1001", 300.00, false);
    }
}