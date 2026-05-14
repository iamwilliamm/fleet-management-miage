package com.miageholding.gestionparc.controller;

import com.miageholding.gestionparc.MainApplication;
import com.miageholding.gestionparc.service.AuthService;
import com.miageholding.gestionparc.service.StatistiquesService;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class AccueilController {
    @FXML private Label lblDisponibles;
    @FXML private Label lblEnMission;
    @FXML private Label lblEnReparation;
    @FXML private Label lblTotal;
    
    @FXML
    public void initialize() {
        mettreAJourStatistiques();
    }
    
    private void mettreAJourStatistiques() {
        var stats = StatistiquesService.getInstance().getStatistiquesVehicules();
        lblDisponibles.setText(String.valueOf(stats.getOrDefault("disponibles", 0)));
        lblEnMission.setText(String.valueOf(stats.getOrDefault("enMission", 0)));
        lblEnReparation.setText(String.valueOf(stats.getOrDefault("enReparation", 0)));
        lblTotal.setText(String.valueOf(stats.getOrDefault("total", 0)));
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
    private void handleQuitter() {
        System.exit(0);
    }
    
    @FXML
    private void handleListeVehicules() {
        try {
            MainApplication.showView("vehicules");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @FXML
    private void handleAjouterVehicule() {
        try {
            MainApplication.showView("vehiculeForm");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @FXML
    private void handleListeMissions() {
        try {
            MainApplication.showView("missions");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @FXML
    private void handleNouvelleMission() {
        try {
            MainApplication.showView("missionForm");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @FXML
    private void handleStatistiques() {
        try {
            MainApplication.showView("statistiques");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @FXML
    private void handleGestionUtilisateurs() {
        if (AuthService.getInstance().isAdmin()) {
            try {
                MainApplication.showView("utilisateurs");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}