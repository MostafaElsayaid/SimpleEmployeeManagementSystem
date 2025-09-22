package com.ems.DataBase;

import java.sql.Connection;
import java.sql.DriverManager;

public class DataBaseConnector {
    private Connection connection;

    private DataBaseConnector() {
    }

    public static DataBaseConnector makeConnector(){
        return new DataBaseConnector();
    }

    public Connection getConnection(){
        try {
            final String DRIVER_CLASS = "oracle.jdbc.OracleDriver";
            final String URL = "jdbc:oracle:thin:@//localhost:1521/ORCLPDB";
            final  String USERNAME = "hr";
            final  String PASS = "hr";

            Class.forName(DRIVER_CLASS);
            connection = DriverManager.getConnection(URL,USERNAME,PASS);
            System.out.println("Successfully connected to the DataBase !!");

        }catch (Exception e){
            System.out.println("Flied to connect to DataBase !!");
            System.out.println(e.getMessage());
        }
        return connection;
    }
}
