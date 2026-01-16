package org.example;

import java.sql.*;
import java.util.List;

public class Main {
    // Путь к файлу базы данных SQLite
    private static final String URL = "jdbc:sqlite:cars.db";

    public static void main(String[] args) {
        // Отключаем лишние логи в консоли
        System.setProperty("org.slf4j.simpleLogger.defaultLogLevel", "off");

        try (Connection conn = DriverManager.getConnection(URL)) {
            System.out.println("1. Соединение с базой установлено.");

            // Создаем таблицу
            setupDatabase(conn);

            // Генерируем 30 случайных авто через генератор
            List<Car> randomCars = CarGenerator.generate(30);

            // Сохраняем сгенерированные авто в базу данных
            saveCarsToDb(conn, randomCars);
            System.out.println("2. В базу добавлено 30 случайных автомобилей.");

            // Задание 2
            System.out.println("\n--- [ОТОБРАЖЕНИЕ ВСЕГО СОДЕРЖИМОГО] ---");
            showAllCars(conn);

            System.out.println("\n--- [СПИСОК ВСЕХ ПРОИЗВОДИТЕЛЕЙ] ---");
            showManufacturers(conn);

            System.out.println("\n--- [КОЛИЧЕСТВО АВТО ПО БРЕНДАМ] ---");
            showCountByManufacturer(conn);

        } catch (SQLException e) {
            System.err.println("Ошибка работы с БД: " + e.getMessage());
        }
    }

    // Метод для создания таблицы
    private static void setupDatabase(Connection conn) throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS Cars (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "manufacturer TEXT, " +
                "model TEXT, " +
                "engine_capacity REAL, " +
                "year INTEGER, " +
                "color TEXT, " +
                "body_type TEXT);";
        try (Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        }
    }

    // Метод для сохранения списка объектов Car в базу данных
    private static void saveCarsToDb(Connection conn, List<Car> cars) throws SQLException {
        String sql = "INSERT INTO Cars (manufacturer, model, engine_capacity, year, color, body_type) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            for (Car car : cars) {
                pstmt.setString(1, car.brand);
                pstmt.setString(2, car.model);
                pstmt.setDouble(3, car.engineCapacity);
                pstmt.setInt(4, car.year);
                pstmt.setString(5, car.color);
                pstmt.setString(6, car.bodyType);
                pstmt.executeUpdate();
            }
        }
    }

    // Задание 2.3: Отображение всего содержимого
    private static void showAllCars(Connection conn) throws SQLException {
        String sql = "SELECT * FROM Cars";
        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                System.out.printf("ID: %d | %s %s | Объем: %.1f | %dг. | Цвет: %s | Кузов: %s%n",
                        rs.getInt("id"), rs.getString("manufacturer"), rs.getString("model"),
                        rs.getDouble("engine_capacity"), rs.getInt("year"),
                        rs.getString("color"), rs.getString("body_type"));
            }
        }
    }

    // Задание 2.4: Показать всех производителей (уникальных)
    private static void showManufacturers(Connection conn) throws SQLException {
        String sql = "SELECT DISTINCT manufacturer FROM Cars";
        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                System.out.println("- " + rs.getString("manufacturer"));
            }
        }
    }

    // Задание 2.5: Количество автомобилей каждого производителя
    private static void showCountByManufacturer(Connection conn) throws SQLException {
        String sql = "SELECT manufacturer, COUNT(*) as total FROM Cars GROUP BY manufacturer";
        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                System.out.println(rs.getString("manufacturer") + ": " + rs.getInt("total"));
            }
        }
    }
}