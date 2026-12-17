package com.example.toruszterf;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) {
        VBox gyoker = new VBox();
        stage.setTitle("Tórusz térfogata");
        stage.setScene(new Scene(gyoker, 460, 330));
        stage.show();
    }
}
