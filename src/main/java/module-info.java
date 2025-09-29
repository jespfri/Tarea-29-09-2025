module com.example.ejemplocalculadora {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.ejemplocalculadora to javafx.fxml;
    exports com.example.ejemplocalculadora;
}