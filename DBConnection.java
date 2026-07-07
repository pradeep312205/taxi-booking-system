public class DBConnection {
    package com.taxi;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/taxi_booking";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getConnection() {

        Connection con = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(URL, USER, PASSWORD);

            System.out.println("Database Connected Successfully");

        } catch (Exception e) {

            System.out.println("Database Connection Failed");

            e.printStackTrace();

        }

        return con;
    }

    public static void closeConnection(Connection con) {

        try {

            if (con != null) {

                con.close();

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

    }
}
}
