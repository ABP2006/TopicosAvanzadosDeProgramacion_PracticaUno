module com.example.proyectouno {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.example.proyectouno to javafx.fxml;
    opens com.example.proyectouno.controller to javafx.fxml;

    exports com.example.proyectouno;
}