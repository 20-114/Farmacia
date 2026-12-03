package com.sandoval.chacon.farmacia.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class FarmaciaController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }
}
