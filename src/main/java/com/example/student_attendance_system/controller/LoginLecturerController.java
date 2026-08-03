package com.example.student_attendance_system.controller;

import com.example.student_attendance_system.models.ActiveLecturer;
import com.example.student_attendance_system.repos.LecturerLoginRepo;
import com.example.student_attendance_system.utilis.Utility;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;

import javafx.event.ActionEvent;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginLecturerController {
    @FXML
    private TextField staffid_input, password_input;
    @FXML
    private Label error_message;
    @FXML
    private Button loginButton;
    @FXML
    protected void onLoginLecturer(ActionEvent event){
        ActiveLecturer lecturer = ActiveLecturer.getInstance();
        String staffId = staffid_input.getText();
        String password = password_input.getText();

        LecturerLoginRepo repo = new LecturerLoginRepo();
        if(repo.InputFieldEmptyCheck(staffId,password)){
            error_message.setText("All Input Fields must be filled");
            return;
        }

        boolean staffExist = repo.checkStaffIdExist(staffId);
        if(!staffExist){
            error_message.setText("StaffId does not exist");
            return;
        }

        boolean passwordCorrect = repo.LoginConfirmation(staffId, password);
        if(!passwordCorrect){
            error_message.setText("Password Incorrect");
            return;
        }

        lecturer.setUsername("");
        lecturer.setLecturerId(staffId);
        lecturer.setEmail("");
        lecturer.setPhone("");

        error_message.setText("");
        SendAlert("Login","Logged In Successfully", Alert.AlertType.INFORMATION,event);
        staffid_input.setText("");
        password_input.setText("");

        //Utility.changeToScene(getClass(),event,"/com/example/student_attendance_system/lecturer-landing-view.fxml");

    }

    public void SendAlert(String Title, String message,Alert.AlertType alertType, ActionEvent event) {
        Alert alert = new Alert(alertType);
        alert.setTitle(Title);
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait().ifPresent(response ->
        {
            if (response == ButtonType.OK )
            {
                try {
                    Utility.changeToScene(getClass(),event,"/com/example/student_attendance_system/lecturer-landing-view.fxml");
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }

            }
        });

    }
}
