/*
* File: App.java
 * Author: Kocsis Laura
 * Copyright: 2026, Kocsis Laura
 * Group: Én csoport
 * Date: 2026-12-17
 * Github: https://github.com/laurissza/toruszterf.git
 * Licenc: MIT
* */

package com.example.toruszterf;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {

    private static final String NEV= "Kocsis Laura";
    private static final String CSOPORT= "(Én csoport)";
    private static final String DATUM = "2026-12-17";

    private TextField rMezo;
    private TextField nagyRMezo;
    private Label eredmenyLabel;

    @Override
    public void start(Stage stage) {

        Label cimLabel = new Label("Tórusz térfogatának kiszámolása");
        cimLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        Label leirasLabel = new Label("A program kiszámítja egy tórusz sugarát.\n"

                +"\nAdjuk meg a generáló kör sugarát (r) és a forgástengely\n"
                +"és a kör középpontjának távolságát (R)!\n"
                + "Képlet: V = 2·π²·R·r²");

        rMezo = new TextField();
        rMezo.setPromptText("pl. 2");
        nagyRMezo = new TextField();
        nagyRMezo.setPromptText("pl. 1");

        GridPane racs = new GridPane();
        racs.setHgap(10);
        racs.setVgap(10);
        racs.add(new Label("Generáló kör sugara (r):"), 0, 0);
        racs.add(rMezo, 1, 0);
        racs.add(new Label("Tengely–középpont távolság (R):"), 0, 1);
        racs.add(nagyRMezo, 1, 1);

        Button szamitGomb = new Button("Szamitás");
        szamitGomb.setDefaultButton(true);
        szamitGomb.setOnAction(e -> szamit());

        Button nevjegyGomb = new Button("Névjegy");
        nevjegyGomb.setOnAction(e -> nevjegy());

        Button kilepesGomb = new Button("Kilépés");
        kilepesGomb.setOnAction(e -> Platform.exit());

        eredmenyLabel = new Label("Térfogat: ");
        eredmenyLabel.setStyle("-fx-font-size: 14px;");

        HBox gombok = new HBox(10, szamitGomb, nevjegyGomb, kilepesGomb);
        gombok.setAlignment(Pos.CENTER);

        VBox gyoker = new VBox(15, cimLabel, leirasLabel, racs, gombok, eredmenyLabel);
        gyoker.setPadding(new Insets(20));

        stage.setTitle("Tórusz térfogata");
        stage.setScene(new Scene(gyoker, 460, 330));
        stage.show();
    }


    private double terfogat (double r, double nagyR){
        return 2 * Math.PI * Math.PI * nagyR * r * r;
    }

    private void szamit(){
        try{
            double r = beolvas(rMezo, "r");
            double nagyR= beolvas(nagyRMezo, "R");
            double v = terfogat(r, nagyR);
            eredmenyLabel.setText(String.format("Térfogat: %.2f",v));
        } catch (IllegalArgumentException ex){
            eredmenyLabel.setText("Térfogat: ");
            Alert hiba = new Alert(Alert.AlertType.ERROR);
            hiba.setTitle("Hiba");
            hiba.setHeaderText("Hibás adat");
            hiba.setContentText(ex.getMessage());
            hiba.showAndWait();
        }
    }

    private double beolvas (TextField mezo, String nev){
        String szoveg = mezo.getText().trim().replace(',', '.');
        double ertek;
        try{
            ertek = Double.parseDouble(szoveg);
        }catch (NumberFormatException ex){
            throw new IllegalArgumentException("Az " + nev + " értéke nem szám!");
        }
        if (ertek <= 0){
            throw new IllegalArgumentException("Az " + nev + " értéke legyen pozitív!");
        }
        return ertek;
    }

    private void nevjegy() {
        Alert alert=new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Névjegy");
        alert.setHeaderText("Tórusz térfogatának kiszámítása");
        alert.setContentText(
                "Név: " + NEV + "\n"
                        + "Csoport: " + CSOPORT + "\n"
                        + "Dátum: " + DATUM + "\n"
                        + "Verzió: 1.0"
        );
        alert.showAndWait();
    }

}
