package com.grocery.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Өгөгдлийн сантай холбогдох холболтыг удирддаг класс (Database Connection).
 */
public class DBConnection {
    // MySQL өгөгдлийн сангийн хаяг, бааз болон цагийн бүсийн тохиргоо
    private static final String URL = "jdbc:mysql://localhost:3306/hunsnii_delguur?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    // Өгөгдлийн сан руу нэвтрэх хэрэглэгчийн нэр
    private static final String USER = "root";
    // Өгөгдлийн сан руу нэвтрэх нууц үг
    private static final String PASSWORD = "1578";

    /**
     * Өгөгдлийн сантай шинэ холболт (Connection) үүсгэж буцаах функц.
     */
    public static Connection getConnection() throws SQLException {
        try {
            // MySQL JDBC драйверийг санах ойд ачаална (Driver Loading)
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL JDBC Driver олдсонгүй!", e);
        }
        //DriverManager ашиглан холболтыг нээж буцаана
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
