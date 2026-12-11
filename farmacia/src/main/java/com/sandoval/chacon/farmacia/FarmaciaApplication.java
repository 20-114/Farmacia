package com.sandoval.chacon.farmacia;

import com.sandoval.chacon.farmacia.util.I18nManager;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class FarmaciaApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(
                FarmaciaApplication.class.getResource("farmacia-view.fxml"),
                I18nManager.getBundle());
        Scene scene = new Scene(fxmlLoader.load(), 1000, 550);
        stage.setTitle(I18nManager.get("app.title"));
        stage.setScene(scene);
        stage.show();
    }
}
