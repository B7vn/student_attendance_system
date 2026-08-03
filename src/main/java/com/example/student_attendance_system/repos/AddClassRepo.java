package com.example.student_attendance_system.repos;

import com.example.student_attendance_system.utilis.DBAccess;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AddClassRepo {
    private final Connection connection;

    public AddClassRepo() {
        this.connection = DBAccess.getInstance().getConnection();
    }

    public void CreateClass(String ClassName, String YearGroup){
        String query = "CREATE TABLE " +ClassName+" " + YearGroup+"( " +
                "id int(11) PRIMARY KEY NOT NULL AUTO_INCREMENT," +
                "indexNumber VARCHAR(15) NOT NULL," +
                "studentName VARCHAR(100) NOT NULL)";
        try(PreparedStatement ps = connection.prepareStatement(query)){
            ps.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
