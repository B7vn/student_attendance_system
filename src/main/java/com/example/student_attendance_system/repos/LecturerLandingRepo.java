package com.example.student_attendance_system.repos;

import com.example.student_attendance_system.utilis.DBAccess;

import java.sql.*;

public class LecturerLandingRepo {
    private final Connection connection;

    public LecturerLandingRepo() {
        this.connection = DBAccess.getInstance().getConnection();
    }

    public int CheckTableCount(String table){
        String query = "SELECT COUNT(*) FROM " + table;
        try(PreparedStatement ps = connection.prepareStatement(query)){
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                return rs.getInt(1);
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return 0;
    }
    public int CheckPresentCount(String week){
        String query = "SELECT COUNT(*) FROM attendance1 WHERE " +week + " = ?";
        try(PreparedStatement ps = connection.prepareStatement(query)){
            ps.setString(1,"Present");
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                return rs.getInt(1);
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return 0;
    }
    public int CheckAbsentCount(String week){
        String query = "SELECT COUNT(*) FROM attendance1 WHERE " +week + " = ?";
        try(PreparedStatement ps = connection.prepareStatement(query)){
            ps.setString(1,"Absent");
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                return rs.getInt(1);
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return 0;
    }

    public int CheckColumns(){
        String query = "SELECT * FROM attendance1  WHERE 1 = 0";
        int columnCount = 0;
        try (PreparedStatement ps = connection.prepareStatement(query)) {
            ResultSet rs = ps.executeQuery();
            ResultSetMetaData metaData = rs.getMetaData();
            columnCount = metaData.getColumnCount();
            return columnCount - 1;
        }


        catch (SQLException e){
            e.printStackTrace();
        }
        return 0;
    }
}

