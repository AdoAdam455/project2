module com.example.szavazas {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.szavazas to javafx.fxml;
    exports com.example.szavazas;
}