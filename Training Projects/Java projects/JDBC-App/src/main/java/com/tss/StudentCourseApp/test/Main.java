package com.tss.StudentCourseApp.test;

import com.tss.StudentCourseApp.controller.CourseController;
import com.tss.config.DBConnection;
import com.tss.StudentCourseApp.controller.StudentController;

import java.sql.Connection;

public class Main {
    public static void main(String[] args) {
        Connection connection = DBConnection.connect();

        new AppMenu().startMenu();

    }

//    Connection.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE)

}
