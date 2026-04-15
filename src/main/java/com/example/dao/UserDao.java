package com.example.dao;

import com.example.model.Address;
import com.example.model.User;
import com.example.util.ConnectionManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class UserDao {

    // 1. Создание таблицы users
    public void createTable() {
        String sql = """
            CREATE TABLE IF NOT EXISTS users (
                id UUID PRIMARY KEY,
                first_name VARCHAR(50) NOT NULL,
                last_name VARCHAR(50) NOT NULL,
                age INT NOT NULL
            );
        """;

        try (Connection conn = ConnectionManager.getConnection();   // в conn URL, USER, PASSWORD
             Statement stmt = conn.createStatement()) {             // createStatement - создает объект для отправки запросов в базу данных
            stmt.execute(sql);                                      //  отправляет запрос в бд
            System.out.println("Таблица users создана");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 2. Добавление пользователя
    public void save(User user) {
        String sql = "INSERT INTO users (id, first_name, last_name, age) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setObject(1, user.getId());
            ps.setString(2, user.getFirstName());
            ps.setString(3, user.getLastName());
            ps.setInt(4, user.getAge());
            ps.executeUpdate();

            //System.out.println("Пользователь добавлен: " + user);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 3. Получение пользователя по ID
    public User findById(UUID id) {
        String sql = "SELECT * FROM users WHERE id = ?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setObject(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new User(
                        (UUID) rs.getObject("id"),
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getInt("age")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // 4. Получение всех пользователей
    public  List<User> findAll() {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM users";

        try (Connection conn = ConnectionManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                users.add(new User(
                        (UUID) rs.getObject("id"),
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getInt("age")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return users;
    }

    // 5. Обновление пользователя
    public void update(User user) {
        String sql = """
            UPDATE users
            SET first_name = ?, last_name = ?, age = ?
            WHERE id = ?
        """;

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, user.getFirstName());
            ps.setString(2, user.getLastName());
            ps.setInt(3, user.getAge());
            ps.setObject(4, user.getId());
            ps.executeUpdate();

            System.out.println("Пользователь обновлён: " + user);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 6. Удаление пользователя по ID
    public void deleteById(UUID id) {
        String sql = "DELETE FROM users WHERE id = ?";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setObject(1, id);
            ps.executeUpdate();

            System.out.println("Пользователь с id " + id + " удалён");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 7. Удаление всех пользователей
    public  void deleteAll() {
        String deleteAddresses = "DELETE FROM user_address";
        String deleteUsers = "DELETE FROM users";
        try (
                Connection conn = ConnectionManager.getConnection();
                Statement stmt = conn.createStatement()
        ) {
            stmt.executeUpdate(deleteAddresses); // сначала удаляем адреса
            stmt.executeUpdate(deleteUsers);     // потом пользователей
            System.out.println("Все пользователи и адреса удалены");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    //8. Поиск пользователей по дому
    public List<User> findUsersByHouse(int houseNumber) {
        List<User> users = new ArrayList<>();
        String sql = """
        SELECT u.id, u.first_name, u.last_name, u.age,
               a.id AS address_id, a.city, a.street, a.house
        FROM users u
        JOIN user_address a ON u.id = a.user_id
        WHERE a.house = ?
    """;
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, houseNumber);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                User user = new User();
                user.setId((UUID) rs.getObject("id"));
                user.setFirstName(rs.getString("first_name"));
                user.setLastName(rs.getString("last_name"));
                user.setAge(rs.getInt("age"));
                Address address = new Address();
                address.setId((UUID) rs.getObject("address_id"));
                address.setCity(rs.getString("city"));
                address.setStreet(rs.getString("street"));
                address.setHouse(rs.getInt("house"));
                user.setAddress(address); // 👈 связываем
                users.add(user);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return users;
    }
    public List<User> findAllWithAddress() {
        List<User> users = new ArrayList<>();

        String sql = """
        SELECT u.id, u.first_name, u.last_name, u.age,
               a.id AS address_id, a.city, a.street, a.house
        FROM users u
        LEFT JOIN user_address a ON u.id = a.user_id
    """;

        try (Connection conn = ConnectionManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                User user = new User();
                user.setId((UUID) rs.getObject("id"));
                user.setFirstName(rs.getString("first_name"));
                user.setLastName(rs.getString("last_name"));
                user.setAge(rs.getInt("age"));

                if (rs.getObject("address_id") != null) {
                    Address address = new Address();
                    address.setId((UUID) rs.getObject("address_id"));
                    address.setCity(rs.getString("city"));
                    address.setStreet(rs.getString("street"));
                    address.setHouse(rs.getInt("house"));
                    user.setAddress(address);
                }

                users.add(user);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return users;
    }
}