module com.sawa.client {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.sawa.shared;

    exports com.sawa.client;
    opens com.sawa.client.controller to javafx.fxml;
}
