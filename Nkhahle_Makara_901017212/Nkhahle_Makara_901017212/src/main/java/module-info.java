module com.example.vms {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.example.vms to javafx.fxml;
    opens com.example.vms.controllers to javafx.fxml;
    exports com.example.vms;
    exports com.example.vms.controllers;
    exports com.example.vms.Models;
    exports com.example.vms.Utils;
}