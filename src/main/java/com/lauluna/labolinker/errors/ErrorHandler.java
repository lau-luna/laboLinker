package com.lauluna.labolinker.errors;

import com.lauluna.labolinker.utilities.Paths;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class ErrorHandler {

    private static boolean javafxInitialized = false;

    /**
     * Crea una nueva ventana de error detallando el mensaje pasado como argumento.
     * @param errorMessage
     */
    public static void showErrorWindow(String errorMessage) {
        if (!javafxInitialized) {
            // Inicializar JavaFX si no está inicializado
            Platform.startup(() -> {});
            javafxInitialized = true;
        }

        Platform.runLater(() -> {
            try {
                // Crear fxml loader
                FXMLLoader loader = new FXMLLoader(ErrorApplication.class.getResource(Paths.ERROR_VIEW));
                // Crear scene
                Scene scene = new Scene(loader.load(), 480, 220);

                // Crear stage
                Stage errorStage = new Stage();
                errorStage.setTitle("Error");
                errorStage.setScene(scene);
                errorStage.setResizable(false);

                // Cambiar mensaje de error
                ErrorController controller = loader.getController();
                controller.setErrorMessage(errorMessage);

                // Mostrar stage
                errorStage.show();
            } catch (IOException e) {
                e.printStackTrace();
            }
        });
    }
}
