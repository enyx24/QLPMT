package com.example.qlpmt;

import java.sql.Connection;

import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.util.logging.Level;
import java.util.logging.Logger;

public class TestDBConnection {
    public static Connection getConnection () {
        Connection connection = null;
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");

            String url = "jdbc:sqlserver://LAPTOP-FN3342IB\\SQLEXPRESS;databaseName=QLPK";
            String user = "sa"; // replace with your username
            String password = "nhan123"; // replace with your password
            connection = (Connection) DriverManager.getConnection(url, user, password);


        } catch (ClassNotFoundException | java.sql.SQLException e) {
            Logger.getLogger(DBConnection.class.getName()).log(Level.SEVERE, null, e);
        }
        return connection;
    }
}
