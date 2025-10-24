package com.example.vms.controllers;

import com.example.vms.Utils.Validator;
import com.example.vms.Models.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Region;
import javafx.stage.FileChooser;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class MainController {

    @FXML private ComboBox<String> typeCombo;
    @FXML private TextField brandField;
    @FXML private TextField modelField;
    @FXML private TextField yearField;

    @FXML private Label doorsLabel;
    @FXML private TextField doorsField;

    @FXML private Label capacityLabel;
    @FXML private TextField capacityField;

    @FXML private Label loadLabel;
    @FXML private TextField loadField;

    @FXML private Button addBtn;
    @FXML private Button clearBtn;
    @FXML private Button exportBtn;

    @FXML private TextArea outputArea;
    @FXML private Label statusLabel;

    private final ObservableList<String> types = FXCollections.observableArrayList("Car", "Bus", "Truck");
    private final List<Vehicle> vehicles = new ArrayList<>();
    private Validator Validator;

    @FXML
    public void initialize() {
        typeCombo.setItems(types);
        typeCombo.getSelectionModel().selectFirst();
        updateFieldVisibility();

        // UI effects
        DropShadow drop = new DropShadow();
        addBtn.addEventHandler(MouseEvent.MOUSE_ENTERED, e -> addBtn.setEffect(drop));
        addBtn.addEventHandler(MouseEvent.MOUSE_EXITED, e -> addBtn.setEffect(null));

        clearBtn.addEventHandler(MouseEvent.MOUSE_ENTERED, e -> clearBtn.setEffect(drop));
        clearBtn.addEventHandler(MouseEvent.MOUSE_EXITED, e -> clearBtn.setEffect(null));

        exportBtn.addEventHandler(MouseEvent.MOUSE_ENTERED, e -> exportBtn.setEffect(drop));
        exportBtn.addEventHandler(MouseEvent.MOUSE_EXITED, e -> exportBtn.setEffect(null));

        // listeners
        typeCombo.setOnAction(e -> updateFieldVisibility());

        addBtn.setOnAction(e -> onAddVehicle());
        clearBtn.setOnAction(e -> onClearFields());
        exportBtn.setOnAction(e -> onExport());

        refreshOutput();
    }

    private void updateFieldVisibility() {
        String type = typeCombo.getValue();
        boolean isCar = "Car".equals(type);
        boolean isBus = "Bus".equals(type);
        boolean isTruck = "Truck".equals(type);

        doorsLabel.setVisible(isCar);
        doorsField.setVisible(isCar);

        capacityLabel.setVisible(isBus);
        capacityField.setVisible(isBus);

        loadLabel.setVisible(isTruck);
        loadField.setVisible(isTruck);

        // clear specific fields when switching
        doorsField.setText("");
        capacityField.setText("");
        loadField.setText("");
    }

    private void onAddVehicle() {
        statusLabel.setText("");
        String type = typeCombo.getValue();
        String brand = brandField.getText();
        String model = modelField.getText();
        String yearStr = yearField.getText();

        if (!Validator.isNonEmpty(brand) || !Validator.isNonEmpty(model)) {
            statusLabel.setText("Brand and Model are required.");
            return;
        }

        Integer year = Validator.parseYear(yearStr);
        if (year == null) {
            statusLabel.setText("Invalid year. Enter a valid numerical year.");
            return;
        }

        try {
            Vehicle v = null;
            switch (type) {
                case "Car":
                    Integer doors = Validator.parseInt(doorsField.getText());
                    if (doors == null || doors <= 0) { statusLabel.setText("Invalid number of doors."); return; }
                    v = new Car(brand, model, year, doors);
                    break;
                case "Bus":
                    Integer cap = Validator.parseInt(capacityField.getText());
                    if (cap == null || cap <= 0) { statusLabel.setText("Invalid passenger capacity."); return; }
                    v = new Bus(brand, model, year, cap);
                    break;
                case "Truck":
                    Double load = Validator.parseDouble(loadField.getText());
                    if (load == null || load <= 0) { statusLabel.setText("Invalid load capacity."); return; }
                    v = new Truck(brand, model, year, load);
                    break;
                default:
                    statusLabel.setText("Unknown type selected.");
                    return;
            }

            vehicles.add(v);
            refreshOutput();
            statusLabel.setText("Vehicle added.");
            onClearFields();

        } catch (Exception ex) {
            statusLabel.setText("Error creating vehicle: " + ex.getMessage());
        }
    }

    private void onClearFields() {
        brandField.setText("");
        modelField.setText("");
        yearField.setText("");
        doorsField.setText("");
        capacityField.setText("");
        loadField.setText("");
    }

    private void refreshOutput() {
        StringBuilder sb = new StringBuilder();
        int i = 1;
        for (Vehicle v : vehicles) {
            sb.append(String.format("%d) %s\n", i++, v.displayInfo()));
            sb.append("-------------------------\n");
        }
        if (sb.length() == 0) sb.append("No vehicles added yet.\n");
        outputArea.setText(sb.toString());
    }

    private void onExport() {
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Export Vehicles");
        chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text Files", "*.txt"));
        File file = chooser.showSaveDialog(outputArea.getScene().getWindow());
        if (file == null) return;

        try (FileWriter fw = new FileWriter(file)) {
            fw.write(outputArea.getText());
            statusLabel.setText("Exported to " + file.getAbsolutePath());
        } catch (IOException e) {
            statusLabel.setText("Export failed: " + e.getMessage());
        }
    }
}
