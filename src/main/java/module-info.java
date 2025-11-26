module edu.secourse.patientportalguiapp {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires javafx.graphics;


    opens edu.secourse.patientportalguiapp to javafx.fxml;
    exports edu.secourse.patientportalguiapp;
}