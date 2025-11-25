package edu.secourse.patientportalguiapp;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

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
    private void OnNewAppointmentClicked()
    {
        selectedText.setText("New Appointment Clicked");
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
}
