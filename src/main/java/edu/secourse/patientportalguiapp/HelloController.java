package edu.secourse.patientportalguiapp;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import javafx.event.ActionEvent;
import java.io.IOException;

public class HelloController {
    @FXML
    private Label dashboardText;

    @FXML
    private Label selectedText;

    @FXML
    private void OnSearchAppointmentsByPatientClicked()
    {
        selectedText.setText("Search Appointments by Patient Clicked");
    }

    @FXML
    private void OnSearchAppointmentsByDoctorClicked()
    {
        selectedText.setText("Search Appointments by Doctor Clicked");
    }

    @FXML
    private void OnNewAppointmentClicked(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(
            getClass().getResource("/edu/secourse/patientportalguiapp/CreateAppointment.fxml")
        );

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }

    @FXML
    private void OnNewPatientClicked()
    {
        selectedText.setText("New Patient Clicked");
    }

    @FXML
    private void OnNewDoctorClicked()
    {
        selectedText.setText("New Doctor Clicked");
    }

    @FXML
    private void OnExitApplication()
    {
        System.exit(0);
    }
}
