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
import java.util.Objects;

public class DashboardController {
    @FXML
    private Label dashboardText;

    @FXML
    private Label selectedText;

    @FXML
    private void OnSearchAppointmentsByPatientClicked() {
        try {
            selectedText.setText("Search Appointments by Patient Clicked");
        } catch (Exception _) {
            selectedText.setText("Invalid selection.");
        }
    }

    @FXML
    private void OnSearchAppointmentsByDoctorClicked() {
        try {
            selectedText.setText("Search Appointments by Doctor Clicked");
        } catch (Exception _) {
            selectedText.setText("Invalid selection.");
        }
    }

    @FXML
    private void OnNewAppointmentClicked(ActionEvent event) throws IOException {
        try {
            Parent root = FXMLLoader.load(
                    Objects.requireNonNull(getClass().getResource("/edu/secourse/patientportalguiapp/CreateAppointment.fxml"))
            );

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception _) {
            selectedText.setText("Error initializing dashboard.");
        }
    }

    @FXML
    private void OnNewPatientClicked() {
        try {
            selectedText.setText("New Patient Clicked");
        } catch (Exception _) {
            selectedText.setText("Invalid selection.");
        }
    }

    @FXML
    private void OnNewDoctorClicked() {
        try {
            selectedText.setText("New Doctor Clicked");
        } catch (Exception _) {
            selectedText.setText("Invalid selection.");
        }
    }

    @FXML
    private void OnExitApplication() {
        System.exit(0);
    }
}
