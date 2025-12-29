package com.company;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    public static Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/company_db";
        String user = "root";
        String password = "Imrani@1"; // replace this
        return DriverManager.getConnection(url, user, password);
    }
}
