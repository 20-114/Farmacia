module com.sandoval.chacon.farmacia {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;
    requires java.sql;
    requires com.oracle.database.jdbc;

    opens com.sandoval.chacon.farmacia to javafx.fxml;
    exports com.sandoval.chacon.farmacia;
    exports com.sandoval.chacon.farmacia.controller;
    opens com.sandoval.chacon.farmacia.controller to javafx.fxml;
}