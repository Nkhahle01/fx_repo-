# Vehicle Management System - Architecture

## Class Hierarchy

```
Vehicle (Base Class)
├── brand: String
├── model: String
├── year: int
├── displayInfo(): String
├── calculateAge(): int
└── Constructor(brand, model, year)
    │
    ├── Car (Subclass)
    │   ├── numDoors: int
    │   ├── Constructor(brand, model, year, numDoors) → super()
    │   └── @Override displayInfo(): String
    │
    ├── Bus (Subclass)
    │   ├── passengerCapacity: int
    │   ├── Constructor(brand, model, year, passengerCapacity) → super()
    │   └── @Override displayInfo(): String
    │
    └── Truck (Subclass)
        ├── loadCapacity: double
        ├── Constructor(brand, model, year, loadCapacity) → super()
        └── @Override displayInfo(): String
```

## Application Flow

```
MainApp.java (Entry Point)
    │
    ├── Loads FXML: /com/example/vms/MainView.fxml
    ├── Loads CSS: /css/style.css
    └── Creates Scene (800x700)
         │
         └── MainView.fxml
              │
              ├── Controller: MainController.java
              ├── 24 UI Nodes (all with fx:id)
              └── Event Handlers
                   │
                   └── MainController.java
                        │
                        ├── Uses Validator.java (static methods)
                        ├── Creates Vehicle objects (polymorphic)
                        ├── Stores in List<Vehicle>
                        └── Displays via displayInfo() override
```

## Package Structure

```
com.example.vms
├── MainApp.java              [JavaFX Application]
├── controllers/
│   └── MainController.java   [FXML Controller]
├── Models/
│   ├── Vehicle.java          [Abstract concept - base]
│   ├── Car.java              [Concrete - extends Vehicle]
│   ├── Bus.java              [Concrete - extends Vehicle]
│   └── Truck.java            [Concrete - extends Vehicle]
└── Utils/
    └── Validator.java        [Static utility methods]
```

## Data Flow

```
User Input (GUI)
    ↓
MainController.onAddVehicle()
    ↓
Validator (static validation)
    ↓
Vehicle Subclass Creation (Car/Bus/Truck)
    ↓
List<Vehicle> storage
    ↓
refreshOutput()
    ↓
vehicle.displayInfo() [polymorphic call]
    ↓
TextArea Display
```

## UI Component Hierarchy

```
VBox (rootVBox) [fx:id]
├── Label (titleLabel) "Vehicle Management System"
├── GridPane (inputGrid)
│   ├── Label (typeLabel) + ComboBox (typeCombo)
│   ├── Label (brandLabel) + TextField (brandField)
│   ├── Label (modelLabel) + TextField (modelField)
│   ├── Label (yearLabel) + TextField (yearField)
│   ├── Label (doorsLabel) + TextField (doorsField)       [Car]
│   ├── Label (capacityLabel) + TextField (capacityField) [Bus]
│   └── Label (loadLabel) + TextField (loadField)         [Truck]
├── HBox (buttonBox)
│   ├── Button (addBtn) "Add Vehicle"
│   ├── Button (clearBtn) "Clear Fields"
│   └── Button (exportBtn) "Export to File"
├── Label (outputTitle) "Vehicle List:"
├── TextArea (outputArea) [displays vehicles]
└── Label (statusLabel) [status messages]
```

## CSS Class Mapping

```
UI Element          → CSS Class          → Styling
────────────────────────────────────────────────────
VBox root           → .root              → Green gradient background
Title Label         → .title             → Bold, 28px, drop shadow
Field Labels        → .field-label       → Bold, 14px, green text
GridPane            → .input-panel       → White bg, shadow, rounded
TextFields          → .text-field        → Light gray bg, green focus
ComboBox            → .combo-box         → Light gray bg, green focus
Add Button          → .primary-btn       → Green gradient, hover scale
Clear/Export        → .secondary-btn     → Blue gradient, hover scale
Output TextArea     → .output-area       → Monospace, bordered
Status Label        → .status-label      → Bold blue text
```

## Method Override Pattern

```java
// Base Class
public class Vehicle {
    public String displayInfo() {
        return String.format("Type: Generic Vehicle\n...");
    }
}

// Subclass
public class Car extends Vehicle {
    @Override
    public String displayInfo() {
        return String.format("Type: Car\n...\nDoors: %d\n...", numDoors);
    }
}
```

## Inheritance Relationships

```
┌─────────────────────────────────────────┐
│         Vehicle (Base Class)            │
│  - brand, model, year                   │
│  + displayInfo(), calculateAge()        │
└────────────┬────────────────────────────┘
             │ extends
    ┌────────┴────────┬────────────────┐
    │                 │                │
┌───▼─────┐      ┌───▼─────┐     ┌───▼──────┐
│   Car   │      │   Bus   │     │  Truck   │
│ +doors  │      │ +seats  │     │  +load   │
└─────────┘      └─────────┘     └──────────┘
```

## Resource Paths

```
Classpath Resources:
├── /com/example/vms/MainView.fxml
│   └── Loaded by: MainApp.java
│   └── Controller: com.example.vms.controllers.MainController
│
└── /css/style.css
    └── Loaded by: MainApp.java
    └── Applied to: Scene
```

## Module Configuration

```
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
```

## Validation Flow

```
Input Field → Validator Method → Result
─────────────────────────────────────────
Brand/Model → isNonEmpty()     → boolean
Year        → parseYear()      → Integer (1886-3000)
Doors       → parseInt()       → Integer (positive)
Capacity    → parseInt()       → Integer (positive)
Load        → parseDouble()    → Double (positive)
```

## Event Handling

```
User Action               → Handler Method          → Result
────────────────────────────────────────────────────────────
Select Type              → updateFieldVisibility()  → Show/hide fields
Click Add Vehicle        → onAddVehicle()           → Validate & create
Click Clear Fields       → onClearFields()          → Reset form
Click Export to File     → onExport()               → Save to file
Hover over Button        → MouseEvent.ENTERED       → DropShadow effect
Exit from Button         → MouseEvent.EXITED        → Remove effect
```

## Design Patterns Used

1. **Inheritance**: Vehicle → Car/Bus/Truck
2. **Polymorphism**: List<Vehicle> holds all types
3. **Encapsulation**: Private fields with getters
4. **Static Utility**: Validator class
5. **MVC Pattern**: Model (Vehicle) - View (FXML) - Controller (MainController)
6. **Observer Pattern**: JavaFX event handling
7. **Factory Pattern**: Switch statement creates correct vehicle type

## Key OOP Concepts Demonstrated

✅ **Inheritance**: All vehicle types extend base Vehicle class
✅ **Polymorphism**: displayInfo() called on Vehicle reference
✅ **Encapsulation**: Protected fields in base, private in subclasses
✅ **Method Overriding**: Each subclass overrides displayInfo()
✅ **Constructor Chaining**: super() calls parent constructor
✅ **Abstraction**: Vehicle represents abstract concept
✅ **Composition**: MainController has List<Vehicle>
