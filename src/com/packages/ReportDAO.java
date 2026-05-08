package com.packages;

import java.sql.*;

public class ReportDAO {

    public static void stockReport() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM products1");

            System.out.println("\n--- STOCK REPORT ---");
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

    public static void salesReport() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(
                    "SELECT COUNT(*) AS totalOrders, SUM(total) AS revenue FROM orders1");

            if (rs.next()) {
                System.out.println("\n--- SALES REPORT ---");
                System.out.println("Total Orders: " + rs.getInt("totalOrders"));
                System.out.println("Total Revenue: " + rs.getDouble("revenue"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
