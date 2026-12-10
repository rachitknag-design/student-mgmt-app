package com.studentTest.dbTest;

import com.studentApp.config.DBConnection;
import java.sql.Connection;

public class DBTest {
    public static void main(String[] args) {

        try(Connection con = DBConnection.getConnection()) {

            if(con != null) {
                System.out.println("Database connected successfully!");
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}