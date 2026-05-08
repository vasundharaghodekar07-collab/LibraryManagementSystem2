package com.packages;

import java.sql.*;

public class ProductDAO {

    // ---------------- ADD PRODUCT ----------------
    public static void addProduct(String name, int qty, double price) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO products1(name, quantity, price) VALUES(?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setInt(2, qty);
            ps.setDouble(3, price);
            ps.executeUpdate();
            System.out.println("Product added!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ---------------- VIEW PRODUCTS ----------------
    public static void viewProducts() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM products1");

            System.out.println("\nID | Name | Qty | Price");
            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                        rs.getString("name") + " | " +
                        rs.getInt("quantity") + " | " +
                        rs.getDouble("price"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ---------------- GET PRODUCT BY ID (REQUIRED FOR CUSTOMER MENU) ----------------
    public static Product getProductById(int id) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM products1 WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Product(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("quantity"),
                        rs.getDouble("price")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // ---------------- UPDATE PRODUCT ----------------
    public static void updateProduct(int id, int qty) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "UPDATE products1 SET quantity=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, qty);
            ps.setInt(2, id);
            ps.executeUpdate();
            System.out.println("Product updated!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ---------------- DELETE PRODUCT ----------------
    public static void deleteProduct(int id) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "DELETE FROM products1 WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);   // ✅ FIXED (only set once)
            ps.executeUpdate();
            System.out.println("Product deleted!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
