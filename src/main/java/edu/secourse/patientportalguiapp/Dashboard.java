package edu.secourse.patientportalguiapp;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Dashboard extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(Dashboard.class.getResource("Dashboard.fxml"));
            Scene scene = new Scene(fxmlLoader.load(), 640, 660);
            stage.setTitle("Admin Dashboard");
            stage.setScene(scene);
            stage.show();
        } catch (Exception _) {

        }
    }
}
