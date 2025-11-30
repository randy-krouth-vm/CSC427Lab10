package edu.secourse.patientportalguiapp;

import edu.secourse.patientportal.models.Appointment;
import edu.secourse.patientportal.models.Patient;
import edu.secourse.patientportal.models.Doctor;
import javafx.fxml.FXML;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Objects;

import edu.secourse.patientportal.controllers.AppointmentController;

public class CreateAppointmentController {
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("[h:mm a][hh:mm a]");

    private final AppointmentController appointmentController = new AppointmentController();
    private final ArrayList<Patient> patients = new ArrayList<Patient>();
    private final ArrayList<Doctor> doctors = new ArrayList<Doctor>();

    @FXML
    private ComboBox<String> Patient;

    @FXML
    private ComboBox<String> Doctor;

    @FXML
    private DatePicker Date;

    @FXML
    private ComboBox<String> Time;

    @FXML
    private Label Notification;

    @FXML
    public void initialize() {
        try {
            for (int i = 1; i <= 3; ++i) {
                patients.add(new Patient(("User " + i), ("User " + i), ("User " + i), ("User" + i + "@gmail.com")));
                Patient.getItems().addAll(patients.get(i - 1).getName());

                doctors.add(new Doctor(("Doctor " + i), ("Doctor " + i), ("Doctor " + i), ("Doctor " + i + "@gmail.com")));
                Doctor.getItems().addAll(doctors.get(i - 1).getName());
            }

            Time.getItems().addAll("07:00 AM", "08:00 AM", "09:00 AM", "10:00 AM", "11:00 AM",
                    "12:00 PM", "1:00 PM", "2:00 PM", "3:00 PM", "4:00 PM", "5:00 PM",
                    "6:00 PM"
            );
        } catch (Exception _) {
            Notification.setText("Input error.");
        }
    }

    @FXML
    void OnBackClicked(ActionEvent event) throws IOException {
        try {
            Parent root = FXMLLoader.load(
                    Objects.requireNonNull(getClass().getResource("/edu/secourse/patientportalguiapp/Dashboard.fxml"))
            );

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception _) {
            Notification.setText("Error navigating to dashboard.");
        }
    }

    @FXML
    void OnCreateAppointment()
    {
        try {
            Patient patient = new Patient();
            Doctor doctor = new Doctor();

            boolean patientFound = false;
            boolean doctorFound = false;
            boolean dateValid = false;
            boolean timeValid = false;

            if (Patient.getValue() == null) {
                Notification.setText("Please select a Patient.");
                return;
            }

            if (Doctor.getValue() == null) {
                Notification.setText("Please select a Doctor.");
                return;
            }

            if (Date.getValue() == null) {
                Notification.setText("Please select a Date.");
                return;
            }

            if (Time.getValue() == null) {
                Notification.setText("Please select a Time.");
                return;
            }

            for (Patient p : patients) {
                if (p.getUsername().equals(Patient.getValue())) {
                    patient = p;
                    patientFound = true;
                }
            }

            for (Doctor d : doctors) {
                if (d.getUsername().equals(Doctor.getValue())) {
                    doctor = d;
                    doctorFound = true;
                }
            }

            if(!patientFound) {
                IO.println("Patient not found. Please try again.");
            }

            if(!doctorFound) {
                IO.println("Doctor not found. Please try again.");
            }

            LocalDate date = Date.getValue();
            String time = Time.getValue();

            LocalTime localTime = LocalTime.now();
            LocalDateTime dateTime = LocalDateTime.now();

            try {
                localTime = LocalTime.parse(time, TIME_FORMATTER);
                timeValid = true;
            } catch (Exception _){

            }

            try {
                dateTime = LocalDateTime.of(date, localTime);
                dateValid = true;
            } catch (Exception _) {

            }

            if(patientFound && doctorFound && timeValid && dateValid) {
                Appointment appointment = new Appointment(patient, doctor, dateTime);
                appointmentController.createAppointment(appointment);

                Notification.setText("Created Appointment for " + patient.getUsername() + " on " +
                        Date.getValue() + " at " + Time.getValue() + " with " + doctor.getUsername() + ".");
            } else {
                Notification.setText("Invalid selection, please ensure all fields are selected.");
            }

        } catch (Exception _) {
            Notification.setText("Invalid selection, please ensure all fields are selected.");
        }
    }
}
