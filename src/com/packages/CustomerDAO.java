package com.packages;

import java.sql.*;

public class CustomerDAO {

    public static void addCustomer(String name, String contact) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO customers1(name, contact) VALUES(?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, contact);
            ps.executeUpdate();
            System.out.println("Customer added!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
