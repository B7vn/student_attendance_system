package com.example.student_attendance_system.controller;

import com.example.student_attendance_system.models.ActiveLecturer;
import com.example.student_attendance_system.models.AttendanceTable;
import com.example.student_attendance_system.repos.AttendanceRepo;
import com.example.student_attendance_system.repos.LecturerLandingRepo;
import com.example.student_attendance_system.utilis.Utility;
import javafx.beans.binding.Bindings;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.MapValueFactory;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.fxml.Initializable;
import java.net.URL;
import java.util.ArrayList;
import java.util.Map;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;


import java.io.IOException;

public class LecturerLandingController implements Initializable{
    ActiveLecturer lecturer = ActiveLecturer.getInstance();
    LecturerLandingRepo repo = new LecturerLandingRepo();
    AttendanceRepo attendanceRepo = new AttendanceRepo();


    @FXML
    private Label lecturer_name_txt;
    @FXML
    private Label class_size;
    @FXML
    private Label average_attendance;
    @FXML
    private Label averageneAttendees;
    @FXML
    private AnchorPane class_view;
    @FXML
    private PieChart attendancePie;

    @FXML
    private AnchorPane attendance_view;
    @FXML
    private TableView<AttendanceTable> attendance_table;
    @FXML
    private TableColumn<AttendanceTable,String> studentColumn_attendance_view;


    @FXML
    protected void HandleClassView(){
        class_view.setVisible(true);
        attendance_view.setVisible(false);
    };
    @FXML
    protected void HandleAttendanceView(){
        class_view.setVisible(false);
        attendance_view.setVisible(true);
    }
    @FXML
    protected void SignAttendance(ActionEvent event){
        try {
            Utility.openAsPopup(getClass(), event, "/com/example/student_attendance_system/signing-attendance-view.fxml","Signing");
        }
        catch (IOException e){
            e.printStackTrace();
        }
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

        class_view.setVisible(true);
        attendance_view.setVisible(false);
        int columns = repo.CheckColumns();
        int present = repo.CheckPresentCount("week1")/ columns;
        int absent =repo.CheckAbsentCount("week1")/columns;

        class_size.setText("Class Size : " + String.valueOf(repo.CheckTableCount("students")));
        average_attendance.setText("Present : " + String.valueOf(present));
        averageneAttendees.setText("Absent : " + String.valueOf(absent));
//PIE CHART
        ObservableList<PieChart.Data> pieData =FXCollections.observableArrayList(
                new PieChart.Data("Present",present),
                new PieChart.Data("Absent",absent)
        );
        attendancePie.getData().addAll(pieData);
        attendancePie.setTitle("Attendance");
        attendancePie.setAnimated(true);
        attendancePie.setClockwise(true);
        attendancePie.setLabelsVisible(true);

        //TABLE
        ArrayList<String> studentIndex = attendanceRepo.GetIndexInStudents();
        ObservableList<AttendanceTable> completeTableRows = FXCollections.observableArrayList();
        for (int i = 0; i < studentIndex.size(); i++) {
           AttendanceTable att = new AttendanceTable();
           att.setIndexNumber(studentIndex.get(i));
           completeTableRows.add(att);
            System.out.println(completeTableRows.get(i));
        }
        attendance_table.setItems(completeTableRows);

        for (int i = 0; i < studentIndex.size(); i++) {

        }

        for (int i = 0; i < columns; i++) {

            String weekKey = "week" + (i+1);
            TableColumn <AttendanceTable, String> dynamicColumn = new TableColumn<>(weekKey);
            dynamicColumn.setPrefWidth(100);
            attendance_table.getColumns().add(dynamicColumn);
        }



    }
}
