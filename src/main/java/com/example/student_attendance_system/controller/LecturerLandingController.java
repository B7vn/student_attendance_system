package com.example.student_attendance_system.controller;

import com.example.student_attendance_system.models.ActiveLecturer;
import com.example.student_attendance_system.utilis.Utility;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.fxml.Initializable;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;


import java.io.IOException;

public class LecturerLandingController implements Initializable{
    ActiveLecturer lecturer = ActiveLecturer.getInstance();
    @FXML
    private Label lecturer_name_txt;
    @FXML
    private AnchorPane class_view;
    @FXML
    protected void HandleClassView(){
        class_view.setVisible(true);
    };
    @FXML
    protected void HandleAttendanceView(){
        class_view.setVisible(false);
    }
    @FXML
    protected void LogOut(ActionEvent event){

        lecturer.setUsername("");
        lecturer.setLecturerId("");
        lecturer.setEmail("");
        lecturer.setPhone("");
        try {
            Utility.changeToScene(getClass(),event,"/com/example/student_attendance_system/login-lecturer-view.fxml");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void initialize(URL location, ResourceBundle resources){
        lecturer_name_txt.setText(ActiveLecturer.getInstance().getUsername());
    }
}
