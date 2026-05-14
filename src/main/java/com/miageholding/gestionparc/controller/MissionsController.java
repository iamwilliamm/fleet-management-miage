package com.miageholding.gestionparc.controller;

import com.miageholding.gestionparc.MainApplication;
import com.miageholding.gestionparc.model.Mission;
import com.miageholding.gestionparc.service.AuthService;
import com.miageholding.gestionparc.service.MissionService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.List;

public class MissionsController {
    @FXML private TableView<Mission> tableMissions;
    private ObservableList<Mission> missionsList;
    
    @FXML
    public void initialize() {
        chargerMissions();
    }
    
    private void chargerMissions() {
        List<Mission> missions = MissionService.getInstance().findAll();
        missionsList = FXCollections.observableArrayList(missions);
        tableMissions.setItems(missionsList);
    }
    
    @FXML
    private void handleRetour() {
        try {
            MainApplication.showView("accueil");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @FXML
    private void handleDeconnexion() {
        AuthService.getInstance().seDeconnecter();
        try {
            MainApplication.showView("login");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @FXML
    private void handleNouvelle() {
        try {
            MainApplication.showView("missionForm");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @FXML
    private void handleModifier() {
        Mission selected = tableMissions.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Sélectionnez une mission à modifier");
            return;
        }
        try {
            MainApplication.showView("missionForm");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @FXML
    private void handleTerminer() {
        Mission selected = tableMissions.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Sélectionnez une mission");
            return;
        }
        if (MissionService.getInstance().terminer(selected.getId())) {
            chargerMissions();
        }
    }
    
    @FXML
    private void handleAnnuler() {
        Mission selected = tableMissions.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Sélectionnez une mission");
            return;
        }
        if (MissionService.getInstance().annuler(selected.getId())) {
            chargerMissions();
        }
    }
    
    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(message);
        alert.show();
    }
}