
package com.university;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    public static Connection getConnection() throws SQLException {

        String url = "jdbc:mysql://localhost:3306/university";
        String username = "root";
        String password = "root";

        Connection con = DriverManager.getConnection(
                url, username, password
        );

        return con;
    }

    public static void main(String[] args) {

        try {
            Connection con = getConnection();

            System.out.println("Connection Established Successfully!");

            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
