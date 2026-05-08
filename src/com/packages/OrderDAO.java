package com.packages;

import java.sql.*;
import java.util.Scanner;

public class OrderDAO {

    // ---------------- PLACE ORDER (USED BY CUSTOMER) ----------------
    public static void placeOrder(Order order) {

        String sql = "INSERT INTO orders1 (customer_id, total, payment_mode) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false); // ✅ START TRANSACTION

            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, order.getCustomerId());
            ps.setDouble(2, order.getTotal());
            ps.setString(3, order.getPaymentMode());
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            int orderId = 0;
            if (rs.next()) {
                orderId = rs.getInt(1);
            }

            // Insert items + reduce stock
            for (CartItem item : order.getItems()) {

                if (!checkStock(con, item)) {
                    con.rollback(); // ❌ rollback if not enough stock
                    System.out.println("Not enough stock for product ID: " + item.getProductId());
                    return;
                }

                insertOrderItem(con, orderId, item);
                reduceStock(con, item);
            }

            con.commit(); // ✅ COMMIT
            System.out.println("Order placed successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ---------------- CHECK STOCK ----------------
    private static boolean checkStock(Connection con, CartItem item) throws SQLException {
        String sql = "SELECT quantity FROM products1 WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, item.getProductId());
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            int available = rs.getInt("quantity");
            return available >= item.getQuantity();
        }
        return false;
    }

    // ---------------- INSERT ORDER ITEM ----------------
    private static void insertOrderItem(Connection con, int orderId, CartItem item) throws SQLException {
        String sql = "INSERT INTO order_items1 (order_id, product_id, quantity, price) VALUES (?, ?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, orderId);
        ps.setInt(2, item.getProductId());
        ps.setInt(3, item.getQuantity());
        ps.setDouble(4, item.getPrice());
        ps.executeUpdate();
    }

    // ---------------- REDUCE STOCK ----------------
    private static void reduceStock(Connection con, CartItem item) throws SQLException {
        String sql = "UPDATE products1 SET quantity = quantity - ? WHERE id=?";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, item.getQuantity());
        ps.setInt(2, item.getProductId());
        ps.executeUpdate();
    }

    // ---------------- VIEW ORDERS ----------------
    public static void viewOrders() {

        String sql = "SELECT * FROM orders1";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\nOrderID | CustomerID | Total | Payment");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                        rs.getInt("customer_id") + " | " +
                        rs.getDouble("total") + " | " +
                        rs.getString("payment_mode")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ---------------- SIMPLE ORDER CREATION (USED BY USER MENU) ----------------
    public static void createOrder() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Customer ID: ");
        int customerId = sc.nextInt();

        System.out.print("Enter Total Amount: ");
        double total = sc.nextDouble();

        sc.nextLine();
        System.out.print("Payment Mode (Cash/Cashless): ");
        String paymentMode = sc.nextLine();

        String sql = "INSERT INTO orders1 (customer_id, total, payment_mode) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, customerId);
            ps.setDouble(2, total);
            ps.setString(3, paymentMode);
            ps.executeUpdate();

            System.out.println("Order created successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
