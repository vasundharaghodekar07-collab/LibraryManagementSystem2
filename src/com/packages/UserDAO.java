package com.packages;

import java.sql.*;

public class UserDAO {

    public static void register(String username, String password, String role) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO users1(username, password, role) VALUES(?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);
            ps.setString(3, role);
            ps.executeUpdate();
            System.out.println(role + " registered successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ FIXED METHOD
    public static User loginUser(String username, String password) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM users1 WHERE username=? AND password=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {

                return new User(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("role")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
