package com.miageholding.gestionparc.dao;

import com.miageholding.gestionparc.model.Affectation;
import com.miageholding.gestionparc.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AffectationDAO {
    
    public int create(Affectation affectation) throws SQLException {
        String sql = "INSERT INTO affectation (date_debut, date_fin, observations, id_vehicule, id_utilisateur) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setDate(1, Date.valueOf(affectation.getDateDebut()));
            pstmt.setDate(2, affectation.getDateFin() != null ? Date.valueOf(affectation.getDateFin()) : null);
            pstmt.setString(3, affectation.getObservations());
            pstmt.setInt(4, affectation.getIdVehicule());
            pstmt.setInt(5, affectation.getIdUtilisateur());
            pstmt.executeUpdate();
            
            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        return 0;
    }
    
    public Optional<Affectation> findById(int id) throws SQLException {
        String sql = "SELECT * FROM affectation WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapResultSetToAffectation(rs));
                }
            }
        }
        return Optional.empty();
    }
    
    public List<Affectation> findAll() throws SQLException {
        String sql = "SELECT * FROM affectation ORDER BY date_debut DESC";
        List<Affectation> affectations = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                affectations.add(mapResultSetToAffectation(rs));
            }
        }
        return affectations;
    }
    
    public List<Affectation> findByVehicule(int idVehicule) throws SQLException {
        String sql = "SELECT * FROM affectation WHERE id_vehicule = ? ORDER BY date_debut DESC";
        List<Affectation> affectations = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idVehicule);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    affectations.add(mapResultSetToAffectation(rs));
                }
            }
        }
        return affectations;
    }
    
    public List<Affectation> findByUtilisateur(int idUtilisateur) throws SQLException {
        String sql = "SELECT * FROM affectation WHERE id_utilisateur = ? ORDER BY date_debut DESC";
        List<Affectation> affectations = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idUtilisateur);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    affectations.add(mapResultSetToAffectation(rs));
                }
            }
        }
        return affectations;
    }
    
    public Optional<Affectation> findActiveByVehicule(int idVehicule) throws SQLException {
        String sql = "SELECT * FROM affectation WHERE id_vehicule = ? AND date_fin IS NULL ORDER BY date_debut DESC LIMIT 1";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idVehicule);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapResultSetToAffectation(rs));
                }
            }
        }
        return Optional.empty();
    }
    
    public boolean update(Affectation affectation) throws SQLException {
        String sql = "UPDATE affectation SET date_debut = ?, date_fin = ?, observations = ?, id_vehicule = ?, id_utilisateur = ? WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setDate(1, Date.valueOf(affectation.getDateDebut()));
            pstmt.setDate(2, affectation.getDateFin() != null ? Date.valueOf(affectation.getDateFin()) : null);
            pstmt.setString(3, affectation.getObservations());
            pstmt.setInt(4, affectation.getIdVehicule());
            pstmt.setInt(5, affectation.getIdUtilisateur());
            pstmt.setInt(6, affectation.getId());
            return pstmt.executeUpdate() > 0;
        }
    }
    
    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM affectation WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        }
    }
    
    private Affectation mapResultSetToAffectation(ResultSet rs) throws SQLException {
        Affectation affectation = new Affectation();
        affectation.setId(rs.getInt("id"));
        affectation.setDateDebut(rs.getDate("date_debut").toLocalDate());
        Date dateFin = rs.getDate("date_fin");
        if (dateFin != null) affectation.setDateFin(dateFin.toLocalDate());
        affectation.setObservations(rs.getString("observations"));
        affectation.setIdVehicule(rs.getInt("id_vehicule"));
        affectation.setIdUtilisateur(rs.getInt("id_utilisateur"));
        return affectation;
    }
}