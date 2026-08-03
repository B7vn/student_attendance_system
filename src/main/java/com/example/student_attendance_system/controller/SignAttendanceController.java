package com.example.student_attendance_system.controller;

import com.example.student_attendance_system.repos.AttendanceRepo;
import com.example.student_attendance_system.utilis.Utility;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;

public class SignAttendanceController {
    AttendanceRepo repo;

    @FXML
    TextField index_input;
    @FXML
    AnchorPane confirm_view;
    @FXML
    Label error_txt;
    @FXML
    Label username_txt;
    @FXML
    Label indexNo_txt;
    @FXML
    Label email_txt;
    @FXML
    ImageView profile_image;
    @FXML
    protected void CheckIndexNo(){
        repo = new AttendanceRepo();
        String indexNo = index_input.getText();

        boolean indexExist = repo.CheckStudent(indexNo);
        if(indexNo.isEmpty()){
            error_txt.setText("Field must not be empty");
            return;
        }
        if(!indexExist){
            error_txt.setText("Index Number does not exist");
            confirm_view.setVisible(false);
            return;
        }
        error_txt.setText("");
        confirm_view.setVisible(true);
        username_txt.setText(repo.getUsername());
        indexNo_txt.setText(repo.getIndex());
        email_txt.setText(repo.getEmail());
    }
    @FXML
    protected void ConfirmAttendance(){
        repo.ConfirmStudentAttendance("week1");
        SendAlert("Attendance Sign","Attendance Signed Successfully", Alert.AlertType.INFORMATION);
    }

    public void SendAlert(String Title, String message, Alert.AlertType alertType) {
        Alert alert = new Alert(alertType);
        alert.setTitle(Title);
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait().ifPresent(response ->
        {
            if (response == ButtonType.OK )
            {
                index_input.setText("");
                error_txt.setText("");
                username_txt.setText("");
                indexNo_txt.setText("");
                email_txt.setText("");
                confirm_view.setVisible(false);
            }
        });

    }
}
