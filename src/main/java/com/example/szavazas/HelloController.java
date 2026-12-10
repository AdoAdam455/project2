package com.example.szavazas;

import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.ArrayList;
import java.util.Scanner;

public class HelloController {
    @FXML
    private TextField keresTextField;
    @FXML
    private CheckBox igenCheckBox;
    @FXML
    private Label ossszesIgenLabel;
    @FXML
    private Label osszesNemLabel;
    @FXML
    private Label szavazasLabel;
    @FXML
    private ListView<Szavazat> szavazasListView;
    @FXML
    private Label nevLabel;
    @FXML
    private Label frakcioLabel;
    @FXML
    private Label ulohelyLabel;
    @FXML
    private Label szavazatLabel;
    @FXML
    private ComboBox<String> frkacioComboBox;


    @FXML
    private TextField fileTextField;

    ArrayList<Szavazat> szavazatArrayList = new ArrayList<>();

    @FXML
    protected void onBetoltClicked() {
        Scanner scanner = null;



        try {
            scanner = new Scanner(HelloApplication.class.getResourceAsStream("szavazatok.txt"));
            szavazatArrayList.clear();
            szavazasListView.getItems().clear();
            while (scanner.hasNext()) {
                String[] data = scanner.nextLine().split(";");
                szavazatArrayList.add(new Szavazat(
                        data[0], data[1], Integer.parseInt(data[2]), data[3].equalsIgnoreCase("igen")
                ));

            }

            szavazasListView.getItems().addAll(szavazatArrayList);
            szavazasLabel.setText(szavazatArrayList.size() + " szavazat betöltve");
            osszesLabel();
        } catch (Exception e) {
            szavazasLabel.setText("Nem sikerült betölteni");

        } finally {
            if (scanner != null) scanner.close();
        }
    }

    @FXML
    protected void onKeresClicked() {
        boolean checked = igenCheckBox.isSelected();
        szavazasListView.getItems().clear();
        String kereses = keresTextField.getText().trim().toLowerCase();
        String selector = frkacioComboBox.getValue();
        szavazasListView.getItems().clear();
        for (Szavazat szavazat : szavazatArrayList) {
            if (szavazat.nev.contains(kereses) && (selector.equals("Összes") || szavazat.frakcio.equals(selector)) && (!checked || szavazat.szavazott)) {
                szavazasListView.getItems().add(szavazat);
            }

        }

    }

    @FXML
    protected void onListaClicked() {
        Szavazat selected = szavazasListView.getSelectionModel().getSelectedItem();
        nevLabel.setText("Név: " + selected.nev);
        frakcioLabel.setText("Frakció: " + selected.frakcio);
        ulohelyLabel.setText(String.valueOf("Ülőhely: " + selected.hely));
        szavazatLabel.setText("Szavazat: " + (selected.szavazott ? "igen" : "nem"));

    }

    @FXML
    protected void initialize() {
        frkacioComboBox.getItems().addAll("Összes", "FIDESZ", "TISZA", "Mi Hazánk");
        frkacioComboBox.getSelectionModel().selectFirst();


    }
    @FXML
    protected void osszesLabel(){
        int igen = 0;
        int nem = 0;

        for (Szavazat szavazat : szavazatArrayList ) {
            if (szavazat.szavazott == true ){
            igen++;

        }else
            nem++;

        }
        ossszesIgenLabel.setText("Összes igen: " + igen);
        osszesNemLabel.setText("Összes nem: " + nem);
        }

    }












