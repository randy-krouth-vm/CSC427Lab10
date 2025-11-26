package edu.secourse.patientportalguiapp;

import javafx.fxml.FXML;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;

public class CreateAppointmentController {

    @FXML
    private ComboBox<String> Patient;

    @FXML
    private ComboBox<String> Doctor;

    @FXML
    private ComboBox<String> Time;

    @FXML
    private Label Notification;

    @FXML
    public void initialize() {
        Patient.getItems().addAll(
                "Option 1",
                     "Option 2",
                     "Option 3"
        );

        Doctor.getItems().addAll(
                        "Option 1",
                             "Option 2",
                             "Option 3"
        );

        Time.getItems().addAll(
                "00:00", "01:00", "02:00", "03:00", "04:00", "05:00",
                "06:00", "07:00", "08:00", "09:00", "10:00", "11:00",
                "12:00", "13:00", "14:00", "15:00", "16:00", "17:00",
                "18:00", "19:00", "20:00", "21:00", "22:00", "23:00"
        );
    }

    @FXML
    void OnBackClicked(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(
                getClass().getResource("/edu/secourse/patientportalguiapp/hello-view.fxml")
        );

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }

    @FXML
    void OnCreateAppointment()
    {
        Notification.setText("Created Appointment with " + Doctor.getValue());
    }
}
