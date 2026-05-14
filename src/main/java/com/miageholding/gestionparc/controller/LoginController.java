package com.miageholding.gestionparc.controller;

import com.miageholding.gestionparc.MainApplication;
import com.miageholding.gestionparc.service.AuthService;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {
    @FXML private TextField txtLogin;
    @FXML private PasswordField txtMotDePasse;
    @FXML private Label lblErreur;
    
    @FXML
    public void handleConnexion() {
        String login = txtLogin.getText();
        String motDePasse = txtMotDePasse.getText();
        
        if (login.isEmpty() || motDePasse.isEmpty()) {
            lblErreur.setText("Veuillez remplir tous les champs");
            return;
        }
        
        if (AuthService.getInstance().seConnecter(login, motDePasse)) {
            try {
                MainApplication.showView("accueil");
            } catch (Exception e) {
                lblErreur.setText("Erreur lors du chargement de l'application");
                e.printStackTrace();
            }
        } else {
            lblErreur.setText("Login ou mot de passe incorrect");
        }
    }
}