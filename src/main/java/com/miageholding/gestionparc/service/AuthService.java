package com.miageholding.gestionparc.service;

import com.miageholding.gestionparc.dao.UtilisateurDAO;
import com.miageholding.gestionparc.model.Utilisateur;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class AuthService {
    private static AuthService instance;
    private UtilisateurDAO utilisateurDAO;
    private Utilisateur utilisateurConnecte;
    
    private AuthService() {
        this.utilisateurDAO = new UtilisateurDAO();
    }
    
    public static AuthService getInstance() {
        if (instance == null) {
            synchronized (AuthService.class) {
                if (instance == null) {
                    instance = new AuthService();
                }
            }
        }
        return instance;
    }
    
    public boolean seConnecter(String login, String motDePasse) {
        try {
            Optional<Utilisateur> optUser = utilisateurDAO.findByLogin(login);
            if (optUser.isPresent()) {
                Utilisateur user = optUser.get();
                if (user.isActif() && user.getMotDePasse().equals(motDePasse)) {
                    this.utilisateurConnecte = user;
                    return true;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public void seDeconnecter() {
        this.utilisateurConnecte = null;
    }
    
    public boolean isConnecte() {
        return utilisateurConnecte != null;
    }
    
    public Utilisateur getUtilisateurConnecte() {
        return utilisateurConnecte;
    }
    
    public boolean isAdmin() {
        return isConnecte() && "ADMIN".equals(utilisateurConnecte.getPrivilege());
    }
    
    public boolean isResponsable() {
        return isConnecte() && ("ADMIN".equals(utilisateurConnecte.getPrivilege()) || "RESPONSABLE".equals(utilisateurConnecte.getPrivilege()));
    }
    
    public boolean peutModifier(Object obj) {
        if (!isConnecte()) return false;
        if (isAdmin()) return true;
        return false;
    }
    
    public boolean peutSupprimer(Object obj) {
        if (!isConnecte()) return false;
        return isAdmin();
    }
}