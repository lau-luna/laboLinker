module com.lauluna.labolinker {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires java.sql;
    requires org.apache.commons.lang3;

    // Abre y exporta el paquete principal
    opens com.lauluna.labolinker to javafx.fxml;
    exports com.lauluna.labolinker;
    exports com.lauluna.labolinker.errors;
    opens com.lauluna.labolinker.errors to javafx.fxml;
}