package com.miageholding.gestionparc.service;

import com.miageholding.gestionparc.dao.VehiculeDAO;
import com.miageholding.gestionparc.model.Vehicule;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class VehiculeService {
    private static VehiculeService instance;
    private VehiculeDAO vehiculeDAO;
    
    private VehiculeService() {
        this.vehiculeDAO = new VehiculeDAO();
    }
    
    public static VehiculeService getInstance() {
        if (instance == null) {
            synchronized (VehiculeService.class) {
                if (instance == null) {
                    instance = new VehiculeService();
                }
            }
        }
        return instance;
    }
    
    public int ajouter(Vehicule vehicule) {
        try {
            return vehiculeDAO.create(vehicule);
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }
    
    public Optional<Vehicule> FindById(int id) {
        try {
            return vehiculeDAO.findById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return Optional.empty();
        }
    }
    
    public Optional<Vehicule> findByImmatriculation(String immatriculation) {
        try {
            return vehiculeDAO.findByImmatriculation(immatriculation);
        } catch (SQLException e) {
            e.printStackTrace();
            return Optional.empty();
        }
    }
    
    public List<Vehicule> findAll() {
        try {
            return vehiculeDAO.findAll();
        } catch (SQLException e) {
            e.printStackTrace();
            return List.of();
        }
    }
    
    public List<Vehicule> findByEtat(String etat) {
        try {
            return vehiculeDAO.findByEtat(etat);
        } catch (SQLException e) {
            e.printStackTrace();
            return List.of();
        }
    }
    
    public List<Vehicule> findDisponibles() {
        try {
            return vehiculeDAO.findDisponibles();
        } catch (SQLException e) {
            e.printStackTrace();
            return List.of();
        }
    }
    
    public boolean modifier(Vehicule vehicule) {
        try {
            return vehiculeDAO.update(vehicule);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean mettreAJourEtat(int id, String etat) {
        try {
            return vehiculeDAO.updateEtat(id, etat);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean mettreAJourKilometrage(int id, double kilometrage) {
        try {
            return vehiculeDAO.updateKilometrage(id, kilometrage);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean supprimer(int id) {
        try {
            return vehiculeDAO.delete(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public int count() {
        try {
            return vehiculeDAO.count();
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }
    
    public int countByEtat(String etat) {
        try {
            return vehiculeDAO.countByEtat(etat);
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }
}