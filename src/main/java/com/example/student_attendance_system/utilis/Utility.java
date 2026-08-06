package com.example.student_attendance_system.utilis;

import javafx.event.Event;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;


public class Utility
{

    // Example use:
    //  Utility.changeToScene (getClass(), event, "myXLM.fxml");
    public static void changeToScene(Class aClass, Event aEvent, String sceneFileStr) throws IOException
    {
        Parent root = FXMLLoader.load (aClass.getResource(sceneFileStr));
        Scene scene = new Scene(root);
        Stage stage = (Stage)((Node) aEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.setTitle("Student Attendance");
        stage.show();

    }

    public static void openAsPopup(Class aClass, Event aEvent, String sceneFileStr, String title) throws IOException
    {
        Parent root = FXMLLoader.load(aClass.getResource(sceneFileStr));
        Scene scene = new Scene(root);

        Stage ownerStage = (Stage) ((Node) aEvent.getSource()).getScene().getWindow();
        Stage popupStage = new Stage();
        popupStage.initOwner(ownerStage);
        popupStage.initModality(Modality.APPLICATION_MODAL); // Blocks interaction with main window
        popupStage.setScene(scene);
        popupStage.setTitle(title);

        popupStage.showAndWait();
    }
}
