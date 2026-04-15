package com.example.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionManager {

    private static final String URL = "jdbc:postgresql://localhost:5432/jdbc_db";
    private static final String USER = "postgres";    //  логин PostgreSQL
    private static final String PASSWORD = "postgres"; //  пароль PostgreSQL

    // Метод возвращает соединение с базой
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
