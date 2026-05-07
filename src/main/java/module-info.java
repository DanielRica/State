module com.example.state {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;

    opens com.example.state to javafx.fxml;
    exports com.example.state;
    exports com.example.state.Controllers;
    opens com.example.state.Controllers to javafx.fxml;
}