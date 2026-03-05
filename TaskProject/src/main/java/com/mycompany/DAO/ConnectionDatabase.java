package com.mycompany.DAO;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectionDatabase {

    public static Connection connectDB() throws Exception {
        String url = "jdbc:mysql://localhost:3307/task-oop-jdbc";
        String username = "root";
        String password = "12345";
        Connection c = DriverManager.getConnection(url, username, password);
        return c;
    }

}
