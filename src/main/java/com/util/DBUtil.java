package com.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

public class DBUtil {
    private static Connection connection;
    Scanner sc = new Scanner(System.in);

    public static Connection getConnection() {
        return connection;
    }

    static {
        try {
            Class.forName("org.h2.Driver");
            System.out.println("Driver Loaded.");
            connection = DriverManager.
                    getConnection("jdbc:h2:D:/PREKSHA", "sa", "");
            System.out.println("Established Connection.");
            connection.setAutoCommit(true);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
