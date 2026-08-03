package com.example.student_attendance_system.utilis;


import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;


public interface IExitable
{
    @FXML
    default void exitClick()
    {
        Alert alert = new Alert (Alert.AlertType.CONFIRMATION,
                "Are you sure you want to Close?");

        alert.showAndWait().ifPresent(response ->
        {
            if (response == ButtonType.OK)
            {
                System.out.println ("Exiting application ...");

                // Save the data to file(s)

                Platform.exit();
            }
        });
    }
}
