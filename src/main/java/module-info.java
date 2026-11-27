module com.example.ligafutbolpadrehurtado {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.example.ligafutbolpadrehurtado to javafx.fxml;
    opens com.example.ligafutbolpadrehurtado.controller to javafx.fxml;
    opens com.example.ligafutbolpadrehurtado.model to javafx.base;

    exports com.example.ligafutbolpadrehurtado;
}
