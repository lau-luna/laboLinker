package com.lauluna.labolinker.errors;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class ErrorController {

    @FXML
    private Button btnAccept;

    @FXML
    private Label lblErrorMessage;

    @FXML
    void click(ActionEvent event) {
        Stage stage = (Stage) btnAccept.getScene().getWindow();
        stage.close();
    }

    public void setErrorMessage(String errorMessage){
        this.lblErrorMessage.setText(errorMessage);
    }

}
