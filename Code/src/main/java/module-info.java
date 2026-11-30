module SwarmDashboard {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires java.prefs;

    opens SwarmDashboard to javafx.fxml;
    exports SwarmDashboard;
}
