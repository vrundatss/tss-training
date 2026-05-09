package com.tss.config;

import java.sql.*;
import java.util.*;
import java.util.stream.*;
import java.io.*;

public class DBConnection {

    private static Connection connection;

    private DBConnection(){

    }

    public static Connection connect(){

        try{

            if(connection == null)
            {
                Properties props = new Properties();

                InputStream input = DBConnection.class
                        .getClassLoader()
                        .getResourceAsStream("db.properties");

                props.load(input);

                // Register the driver
                Class.forName(props.getProperty("db.driver"));

                // Establish the connection
                connection = DriverManager.getConnection(props.getProperty("db.url")
                                , props.getProperty("db.username")
                                ,props.getProperty("db.password"));

                System.out.println("Connection successful....");

            }

        }catch (ClassNotFoundException e)
        {
            System.out.println(e.getMessage());
        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return connection;
    }
}
