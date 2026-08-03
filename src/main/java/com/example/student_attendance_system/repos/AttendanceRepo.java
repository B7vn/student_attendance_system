package com.example.student_attendance_system.repos;

import com.example.student_attendance_system.utilis.DBAccess;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AttendanceRepo {
    private final Connection connection;

    private String image;
    private String username;
    private String index;
    private String email;
    public AttendanceRepo() {
        connection = DBAccess.getInstance().getConnection();
    }

    public boolean CheckStudent(String indexNo){
        String query = "SELECT id, username, email, indexNumber FROM students WHERE indexNumber = ?";
        try( PreparedStatement ps = connection.prepareStatement(query)){

            ps.setString(1, indexNo.trim());

            try(ResultSet rs = ps.executeQuery()){
                if (rs.next()) {
                    System.out.println("Match found! Retrieving data...");

                    username = rs.getString("username");
                    index = rs.getString("indexNumber");
                    email = rs.getString("email");
                    return true;
                }
                else {
                    System.out.println("Match not found!");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;

    }

    public void ConfirmStudentAttendance(String week){
        String weekId = week.toLowerCase();
        String query = "INSERT INTO attendance1(indexNumber,"+ weekId+") VALUES (?,?)";
        try(PreparedStatement ps = connection.prepareStatement(query)){
            ps.setString(1,index);
            ps.setString(2,"Present");
            int insertedRows =  ps.executeUpdate();
            if(insertedRows > 0){
                System.out.println("A new user was inserted successfully!");
            }

        }catch(SQLException e){
            e.printStackTrace();
        }
    }
    public String getImage() {
        return image;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getIndex() {
        return index;
    }
}
