package com.lauluna.labolinker.errors;

import com.lauluna.labolinker.utilities.Paths;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class ErrorApplication extends Application {
    private FXMLLoader loader;

    @Override
    public void start(Stage stage)  throws IOException {
        // Cargar FXML
        this.loader = new FXMLLoader(ErrorApplication.class.getResource(Paths.ERROR_VIEW));

        // Cargar la scene
        Scene scene = new Scene(loader.load(), 480, 220);

        // Crear y mostrar la ventana
        stage.setTitle("Error");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }
}
