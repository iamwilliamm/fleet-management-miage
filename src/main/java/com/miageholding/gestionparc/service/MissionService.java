package com.miageholding.gestionparc.service;

import com.miageholding.gestionparc.dao.MissionDAO;
import com.miageholding.gestionparc.model.Mission;
import com.miageholding.gestionparc.model.Vehicule;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class MissionService {
    private static MissionService instance;
    private MissionDAO missionDAO;
    
    private MissionService() {
        this.missionDAO = new MissionDAO();
    }
    
    public static MissionService getInstance() {
        if (instance == null) {
            synchronized (MissionService.class) {
                if (instance == null) {
                    instance = new MissionService();
                }
            }
        }
        return instance;
    }
    
    public int creer(Mission mission) {
        try {
            int id = missionDAO.create(mission);
            if (id > 0 && mission.getIdVehicule() > 0) {
                VehiculeService.getInstance().mettreAJourEtat(mission.getIdVehicule(), "EN_MISSION");
            }
            return id;
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }
    
    public Optional<Mission> findById(int id) {
        try {
            return missionDAO.findById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return Optional.empty();
        }
    }
    
    public List<Mission> findAll() {
        try {
            return missionDAO.findAll();
        } catch (SQLException e) {
            e.printStackTrace();
            return List.of();
        }
    }
    
    public List<Mission> findByVehicule(int idVehicule) {
        try {
            return missionDAO.findByVehicule(idVehicule);
        } catch (SQLException e) {
            e.printStackTrace();
            return List.of();
        }
    }
    
    public List<Mission> findByResponsable(int idResponsable) {
        try {
            return missionDAO.findByResponsable(idResponsable);
        } catch (SQLException e) {
            e.printStackTrace();
            return List.of();
        }
    }
    
    public List<Mission> findEnCours() {
        try {
            return missionDAO.findByEtat("EN_COURS");
        } catch (SQLException e) {
            e.printStackTrace();
            return List.of();
        }
    }
    
    public boolean modifier(Mission mission) {
        try {
            return missionDAO.update(mission);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean terminer(int id) {
        try {
            Optional<Mission> optMission = missionDAO.findById(id);
            if (optMission.isPresent()) {
                Mission mission = optMission.get();
                mission.setEtat("TERMINEE");
                boolean updated = missionDAO.update(mission);
                if (updated && mission.getIdVehicule() > 0) {
                    VehiculeService.getInstance().mettreAJourEtat(mission.getIdVehicule(), "DISPONIBLE");
                }
                return updated;
            }
            return false;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean annuler(int id) {
        try {
            Optional<Mission> optMission = missionDAO.findById(id);
            if (optMission.isPresent()) {
                Mission mission = optMission.get();
                mission.setEtat("ANNULEE");
                boolean updated = missionDAO.update(mission);
                if (updated && mission.getIdVehicule() > 0) {
                    VehiculeService.getInstance().mettreAJourEtat(mission.getIdVehicule(), "DISPONIBLE");
                }
                return updated;
            }
            return false;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean supprimer(int id) {
        try {
            return missionDAO.delete(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}