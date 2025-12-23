module com.library {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires java.base;
    requires com.google.gson;

    opens com.library to javafx.graphics, javafx.fxml;
    opens com.library.controller to javafx.fxml;
    opens com.library.model to javafx.base, com.google.gson;

    exports com.library;
    exports com.library.controller;
    exports com.library.model;
}