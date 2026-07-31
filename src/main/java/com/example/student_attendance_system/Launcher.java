package com.example.student_attendance_system;

import com.example.student_attendance_system.utilis.DBAccess;
import javafx.application.Application;

public class Launcher {
    public static void main(String[] args) {
        //Application.launch(HelloApplication.class, args);
        //DBAccess dbAccess = new DBAccess();
        if(DBAccess.getInstance().isConnected()){
            System.out.println("Connection Successful");
        }else{
            System.out.println("Connection Failed");
        }
    }
}
