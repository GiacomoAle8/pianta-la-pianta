module com.example.piantalapianta3 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    //requires com.dlsc.formsfx;
    requires org.kordamp.bootstrapfx.core;

    opens com.example.piantalapianta3 to javafx.fxml;
    exports com.example.piantalapianta3;
}