package com.miageholding.gestionparc.service;

import com.miageholding.gestionparc.dao.VehiculeDAO;
import com.miageholding.gestionparc.dao.MissionDAO;
import com.miageholding.gestionparc.dao.AssuranceDAO;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

public class StatistiquesService {
    private static StatistiquesService instance;
    private VehiculeDAO vehiculeDAO;
    private MissionDAO missionDAO;
    private AssuranceDAO assuranceDAO;
    
    private StatistiquesService() {
        this.vehiculeDAO = new VehiculeDAO();
        this.missionDAO = new MissionDAO();
        this.assuranceDAO = new AssuranceDAO();
    }
    
    public static StatistiquesService getInstance() {
        if (instance == null) {
            synchronized (StatistiquesService.class) {
                if (instance == null) {
                    instance = new StatistiquesService();
                }
            }
        }
        return instance;
    }
    
    public Map<String, Integer> getStatistiquesVehicules() {
        Map<String, Integer> stats = new HashMap<>();
        try {
            stats.put("total", vehiculeDAO.count());
            stats.put("disponibles", vehiculeDAO.countByEtat("DISPONIBLE"));
            stats.put("enMission", vehiculeDAO.countByEtat("EN_MISSION"));
            stats.put("enPanne", vehiculeDAO.countByEtat("EN_PANNE"));
            stats.put("horsService", vehiculeDAO.countByEtat("HORS_SERVICE"));
            stats.put("enReparation", vehiculeDAO.countByEtat("EN_REPARATION"));
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return stats;
    }
    
    public int getTotalVehicules() {
        try {
            return vehiculeDAO.count();
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }
    
    public int getVehiculesDisponibles() {
        try {
            return vehiculeDAO.countByEtat("DISPONIBLE");
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }
    
    public int getVehiculesEnMission() {
        try {
            return vehiculeDAO.countByEtat("EN_MISSION");
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }
    
    public double getTauxUtilisation() {
        try {
            int total = vehiculeDAO.count();
            if (total == 0) return 0;
            int enMission = vehiculeDAO.countByEtat("EN_MISSION");
            return (double) enMission / total * 100;
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }
}