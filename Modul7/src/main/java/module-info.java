module com.example.praktikum7 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.j;

    opens com.example.praktikum7 to javafx.fxml;
    opens com.example.praktikum7.controller to javafx.fxml;
    opens com.example.praktikum7.model to javafx.base;

    exports com.example.praktikum7;
    exports com.example.praktikum7.database;
    exports com.example.praktikum7.model;
    exports com.example.praktikum7.dao;
}