package com.example.student_attendance_system.repos;

import com.example.student_attendance_system.utilis.DBAccess;

import java.sql.*;
import java.util.ArrayList;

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
                    System.out.print("Match found! Retrieving data...");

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

    public void ConfirmStudentAttendance(String week, String attendance){
        String weekId = week.toLowerCase();
        String query = "INSERT INTO attendance1(indexNumber,"+ weekId+") VALUES (?,?)";
        try(PreparedStatement ps = connection.prepareStatement(query)){
            ps.setString(1,index);
            ps.setString(2,attendance);
            int insertedRows =  ps.executeUpdate();
            if(insertedRows > 0){
                System.out.println("Attendance signed successfully!");
            }

        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    public ArrayList<String> GetIndexInStudents(){
        ArrayList<String> list = new ArrayList<>();
        String query = "SELECT indexNumber FROM students";
        try (PreparedStatement ps = connection.prepareStatement(query)){
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                list.add(rs.getString("indexNumber"));
            }
            return list;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    public ArrayList<String> GetIndexInAttendance(){
        ArrayList<String> list = new ArrayList<>();
        String query = "SELECT indexNumber FROM attendance1";
        try (PreparedStatement ps = connection.prepareStatement(query)){
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                list.add(rs.getString("indexNumber"));
            }
            return list;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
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

    public void setIndex(String index) {
        this.index = index;
    }
}
