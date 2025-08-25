module com.jeduardsystems.lineascurvas {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;
    requires javafx.graphics;

    opens com.jeduardsystems.lineascurvas to javafx.fxml;
    exports com.jeduardsystems.lineascurvas;
}