package com.awzpact.db;

import java.sql.*;

public class ConnectionProvider {

    public static Connection getCon() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/awzpact", "root", "root"
            );
            return con;
        } catch (Exception e) {
            e.printStackTrace(); // Better for debugging
            return null;
        }
    }
}
