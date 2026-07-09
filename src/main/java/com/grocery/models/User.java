package com.grocery.models;

import com.grocery.database.DBConnection;
import java.sql.*;

/**
 * Хэрэглэгчийн мэдээллийг хадгалах Модель класс.
 * Өгөгдлийн сангийн 'user' хүснэгттэй харилцана.
 */
public class User {
    private int id;
    private String username;
    private String password;
    private String role; // Хэрэглэгчийн эрх: "ADMIN" эсвэл "EMPLOYEE"

    // Хоосон конструктор
    public User() {}

    // Бүх талбартай конструктор
    public User(int id, String username, String password, String role) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.role = role;
    }

    // Getters and Setters (Утга авах болон утга олгох функцүүд)
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    /**
     * Өгөгдлийн сангаас хэрэглэгчийн нэр, нууц үгийг шалгаж нэвтрүүлэх функц.
     * Хэрэв зөв бол User объектыг, буруу бол null буцаана.
     */
    public static User login(String username, String password) {
        String sql = "SELECT * FROM user WHERE username = ? AND password = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            // SQL-д асуултын тэмдэгтүүдийн оронд утгуудыг оноож өгнө (SQL Injection-оос сэргийлнэ)
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    // Олдсон мэдээллийг уншиж User объект үүсгэнэ
                    return new User(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("role")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null; // Хэрэглэгч олдоогүй бол
    }
}
