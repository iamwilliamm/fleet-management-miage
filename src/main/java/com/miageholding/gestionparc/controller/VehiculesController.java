package com.miageholding.gestionparc.controller;

import com.miageholding.gestionparc.MainApplication;
import com.miageholding.gestionparc.model.Vehicule;
import com.miageholding.gestionparc.service.AuthService;
import com.miageholding.gestionparc.service.VehiculeService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.List;

public class VehiculesController {
    @FXML private TableView<Vehicule> tableVehicules;
    @FXML private TextField txtRecherche;
    @FXML private ComboBox<String> cmbFiltre;
    
    private ObservableList<Vehicule> vehiculesList;
    
    @FXML
    public void initialize() {
        chargerVehicules();
        initialiserFiltres();
    }
    
    private void chargerVehicules() {
        List<Vehicule> vehicules = VehiculeService.getInstance().findAll();
        vehiculesList = FXCollections.observableArrayList(vehicules);
        tableVehicules.setItems(vehiculesList);
    }
    
    private void initialiserFiltres() {
        cmbFiltre.getItems().addAll("TOUS", "DISPONIBLE", "EN_MISSION", "EN_PANNE", "HORS_SERVICE", "EN_REPARATION");
        cmbFiltre.setValue("TOUS");
    }
    
    @FXML
    private void handleRecherche() {
        String recherche = txtRecherche.getText().toLowerCase();
        if (recherche.isEmpty()) {
            chargerVehicules();
        } else {
            List<Vehicule> tous = VehiculeService.getInstance().findAll();
            List<Vehicule> filtres = tous.stream()
                .filter(v -> v.getMarque().toLowerCase().contains(recherche) 
                          || v.getModele().toLowerCase().contains(recherche)
                          || v.getImmatriculation().toLowerCase().contains(recherche))
                .toList();
            vehiculesList.clear();
            vehiculesList.addAll(filtres);
        }
    }
    
    @FXML
    private void handleFiltre() {
        String etat = cmbFiltre.getValue();
        if (etat == null || etat.equals("TOUS")) {
            chargerVehicules();
        } else {
            List<Vehicule> filtres = VehiculeService.getInstance().findByEtat(etat);
            vehiculesList.clear();
            vehiculesList.addAll(filtres);
        }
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
    private void handleAjouter() {
        try {
            MainApplication.showView("vehiculeForm");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @FXML
    private void handleModifier() {
        Vehicule selected = tableVehicules.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Sélectionnez un véhicule à modifier");
            return;
        }
        try {
            MainApplication.showView("vehiculeForm");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @FXML
    private void handleSupprimer() {
        Vehicule selected = tableVehicules.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Sélectionnez un véhicule à supprimer");
            return;
        }
        if (!AuthService.getInstance().isAdmin()) {
            showAlert("Vous n'avez pas le droit de supprimer");
            return;
        }
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmation");
        alert.setHeaderText("Voulez-vous vraiment supprimer ce véhicule?");
        if (alert.showAndWait().get() == ButtonType.OK) {
            if (VehiculeService.getInstance().supprimer(selected.getId())) {
                chargerVehicules();
            }
        }
    }
    
    @FXML
    private void handleDetails() {
        Vehicule selected = tableVehicules.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Sélectionnez un véhicule");
            return;
        }
        try {
            MainApplication.showView("vehiculeDetails");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(message);
        alert.show();
    }
}