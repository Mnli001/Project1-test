module com.grocery {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.grocery to javafx.fxml;
    opens com.grocery.controllers to javafx.fxml;
    opens com.grocery.models to javafx.base, javafx.fxml;
    
    exports com.grocery;
    exports com.grocery.controllers;
    exports com.grocery.models;
}
