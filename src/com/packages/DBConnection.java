package com.packages;

import java.sql.*;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/inventorydb1";
    private static final String USER = "root";
    private static final String PASSWORD = "vasu@0110";

    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
