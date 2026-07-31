package com.example.student_attendance_system.utilis;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBAccess {
    private final String Username = "root" ;
    private final String Password = "";
    private final String Database = "student_attendance";
    private final String Driver = "com.mysql.cj.jdbc.Driver";
    private final String URL = "jdbc:mysql://localhost:3306/" + Database;

    private Connection connection;
    public static DBAccess dbAccess;

    public DBAccess() {
        try {
            Class.forName(Driver);
            connection = DriverManager.getConnection(URL,Username,Password);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
//My Singleton
    public static DBAccess getInstance(){
        if(dbAccess == null){
            dbAccess = new DBAccess();
        }
        return dbAccess;
    }

    public boolean isConnected(){
        try {
            return connection != null && !connection.isClosed();
        } catch (Exception e) {
            return false;
        }
    }

    public Connection getConnection(){
        return connection;
    }
}
