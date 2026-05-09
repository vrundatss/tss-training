
package com.tss.MiniProject.FoodOrderingSystem.config;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class DBConnection {

    private DBConnection() {}

    public static Connection connect() {

        try {

            Properties props = new Properties();

            InputStream input = DBConnection.class
                    .getClassLoader()
                    .getResourceAsStream("db.properties");

            props.load(input);

            Class.forName(props.getProperty("db.driver"));

            return DriverManager.getConnection(
                    props.getProperty("db.url"),
                    props.getProperty("db.username"),
                    props.getProperty("db.password")
            );

        } catch (Exception e) {
            throw new RuntimeException("Database connection failed", e);
        }
    }
}
