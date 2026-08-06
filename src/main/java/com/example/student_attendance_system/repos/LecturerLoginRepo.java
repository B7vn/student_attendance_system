package com.example.student_attendance_system.repos;

import com.example.student_attendance_system.models.ActiveLecturer;
import com.example.student_attendance_system.utilis.DBAccess;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LecturerLoginRepo {
    private final Connection connection;

    public LecturerLoginRepo(){
        connection = DBAccess.getInstance().getConnection();
    }
    public boolean InputFieldEmptyCheck(String staffId, String password){
        return staffId.isEmpty() || password.isEmpty();
    }
    //Check if staff id exist
    public boolean checkStaffIdExist(String staffId){
        String query = "SELECT id FROM lecturers WHERE staffid = ?";
        try( PreparedStatement ps = connection.prepareStatement(query)){
            ps.setString(1, staffId);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    //Check if password and email are the same
    public boolean LoginConfirmation(String staffId, String password){
        String query = "SELECT username,email,pwd FROM lecturers WHERE staffid = ?";
        try(PreparedStatement ps = connection.prepareStatement(query)) {

            ps.setString(1, staffId);

            try(ResultSet rs = ps.executeQuery()){
                if (rs.next()) {
                    String pwd = rs.getString("pwd");
                    if(password.equals(pwd)){
                        ActiveLecturer lecturer = ActiveLecturer.getInstance();
                        lecturer.setUsername(rs.getString("username"));
                        lecturer.setLecturerId(staffId);
                        lecturer.setEmail(rs.getString("email"));
                        lecturer.setPhone("");
                    }
                    return password.equals(pwd);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

}
