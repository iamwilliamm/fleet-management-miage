package com.miageholding.gestionparc.dao;

import com.miageholding.gestionparc.model.Mission;
import com.miageholding.gestionparc.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MissionDAO {
    
    public int create(Mission mission) throws SQLException {
        String sql = "INSERT INTO mission (libelle, description, date_debut, date_fin, destination, kilometrage_prevu, kilometrage_realise, etat, id_vehicule, id_responsable) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, mission.getLibelle());
            pstmt.setString(2, mission.getDescription());
            pstmt.setDate(3, Date.valueOf(mission.getDateDebut()));
            pstmt.setDate(4, mission.getDateFin() != null ? Date.valueOf(mission.getDateFin()) : null);
            pstmt.setString(5, mission.getDestination());
            pstmt.setDouble(6, mission.getKilometragePrevu());
            pstmt.setDouble(7, mission.getKilometrageRealise());
            pstmt.setString(8, mission.getEtat());
            pstmt.setInt(9, mission.getIdVehicule());
            pstmt.setInt(10, mission.getIdResponsable());
            pstmt.executeUpdate();
            
            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        return 0;
    }
    
    public Optional<Mission> findById(int id) throws SQLException {
        String sql = "SELECT * FROM mission WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapResultSetToMission(rs));
                }
            }
        }
        return Optional.empty();
    }
    
    public List<Mission> findAll() throws SQLException {
        String sql = "SELECT * FROM mission ORDER BY date_debut DESC";
        List<Mission> missions = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                missions.add(mapResultSetToMission(rs));
            }
        }
        return missions;
    }
    
    public List<Mission> findByVehicule(int idVehicule) throws SQLException {
        String sql = "SELECT * FROM mission WHERE id_vehicule = ? ORDER BY date_debut DESC";
        List<Mission> missions = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idVehicule);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    missions.add(mapResultSetToMission(rs));
                }
            }
        }
        return missions;
    }
    
    public List<Mission> findByResponsable(int idResponsable) throws SQLException {
        String sql = "SELECT * FROM mission WHERE id_responsable = ? ORDER BY date_debut DESC";
        List<Mission> missions = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idResponsable);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    missions.add(mapResultSetToMission(rs));
                }
            }
        }
        return missions;
    }
    
    public List<Mission> findByEtat(String etat) throws SQLException {
        String sql = "SELECT * FROM mission WHERE etat = ? ORDER BY date_debut DESC";
        List<Mission> missions = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, etat);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    missions.add(mapResultSetToMission(rs));
                }
            }
        }
        return missions;
    }
    
    public boolean update(Mission mission) throws SQLException {
        String sql = "UPDATE mission SET libelle = ?, description = ?, date_debut = ?, date_fin = ?, destination = ?, kilometrage_prevu = ?, kilometrage_realise = ?, etat = ?, id_vehicule = ?, id_responsable = ? WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, mission.getLibelle());
            pstmt.setString(2, mission.getDescription());
            pstmt.setDate(3, Date.valueOf(mission.getDateDebut()));
            pstmt.setDate(4, mission.getDateFin() != null ? Date.valueOf(mission.getDateFin()) : null);
            pstmt.setString(5, mission.getDestination());
            pstmt.setDouble(6, mission.getKilometragePrevu());
            pstmt.setDouble(7, mission.getKilometrageRealise());
            pstmt.setString(8, mission.getEtat());
            pstmt.setInt(9, mission.getIdVehicule());
            pstmt.setInt(10, mission.getIdResponsable());
            pstmt.setInt(11, mission.getId());
            return pstmt.executeUpdate() > 0;
        }
    }
    
    public boolean updateEtat(int id, String etat) throws SQLException {
        String sql = "UPDATE mission SET etat = ? WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, etat);
            pstmt.setInt(2, id);
            return pstmt.executeUpdate() > 0;
        }
    }
    
    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM mission WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        }
    }
    
    private Mission mapResultSetToMission(ResultSet rs) throws SQLException {
        Mission mission = new Mission();
        mission.setId(rs.getInt("id"));
        mission.setLibelle(rs.getString("libelle"));
        mission.setDescription(rs.getString("description"));
        mission.setDateDebut(rs.getDate("date_debut").toLocalDate());
        Date dateFin = rs.getDate("date_fin");
        if (dateFin != null) mission.setDateFin(dateFin.toLocalDate());
        mission.setDestination(rs.getString("destination"));
        mission.setKilometragePrevu(rs.getDouble("kilometrage_prevu"));
        mission.setKilometrageRealise(rs.getDouble("kilometrage_realise"));
        mission.setEtat(rs.getString("etat"));
        mission.setIdVehicule(rs.getInt("id_vehicule"));
        mission.setIdResponsable(rs.getInt("id_responsable"));
        return mission;
    }
}