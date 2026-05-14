package com.miageholding.gestionparc.dao;

import com.miageholding.gestionparc.model.Reparation;
import com.miageholding.gestionparc.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ReparationDAO {
    
    public int create(Reparation reparation) throws SQLException {
        String sql = "INSERT INTO reparation (type_reparation, description, date_debut, date_fin, montant, atelier, etat, id_vehicule) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, reparation.getTypeReparation());
            pstmt.setString(2, reparation.getDescription());
            pstmt.setDate(3, Date.valueOf(reparation.getDateDebut()));
            pstmt.setDate(4, reparation.getDateFin() != null ? Date.valueOf(reparation.getDateFin()) : null);
            pstmt.setDouble(5, reparation.getMontant());
            pstmt.setString(6, reparation.getAtelier());
            pstmt.setString(7, reparation.getEtat());
            pstmt.setInt(8, reparation.getIdVehicule());
            pstmt.executeUpdate();
            
            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        return 0;
    }
    
    public Optional<Reparation> findById(int id) throws SQLException {
        String sql = "SELECT * FROM reparation WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapResultSetToReparation(rs));
                }
            }
        }
        return Optional.empty();
    }
    
    public List<Reparation> findAll() throws SQLException {
        String sql = "SELECT * FROM reparation ORDER BY date_debut DESC";
        List<Reparation> reparations = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                reparations.add(mapResultSetToReparation(rs));
            }
        }
        return reparations;
    }
    
    public List<Reparation> findByVehicule(int idVehicule) throws SQLException {
        String sql = "SELECT * FROM reparation WHERE id_vehicule = ? ORDER BY date_debut DESC";
        List<Reparation> reparations = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idVehicule);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    reparations.add(mapResultSetToReparation(rs));
                }
            }
        }
        return reparations;
    }
    
    public List<Reparation> findByEtat(String etat) throws SQLException {
        String sql = "SELECT * FROM reparation WHERE etat = ? ORDER BY date_debut DESC";
        List<Reparation> reparations = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, etat);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    reparations.add(mapResultSetToReparation(rs));
                }
            }
        }
        return reparations;
    }
    
    public boolean update(Reparation reparation) throws SQLException {
        String sql = "UPDATE reparation SET type_reparation = ?, description = ?, date_debut = ?, date_fin = ?, montant = ?, atelier = ?, etat = ?, id_vehicule = ? WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, reparation.getTypeReparation());
            pstmt.setString(2, reparation.getDescription());
            pstmt.setDate(3, Date.valueOf(reparation.getDateDebut()));
            pstmt.setDate(4, reparation.getDateFin() != null ? Date.valueOf(reparation.getDateFin()) : null);
            pstmt.setDouble(5, reparation.getMontant());
            pstmt.setString(6, reparation.getAtelier());
            pstmt.setString(7, reparation.getEtat());
            pstmt.setInt(8, reparation.getIdVehicule());
            pstmt.setInt(9, reparation.getId());
            return pstmt.executeUpdate() > 0;
        }
    }
    
    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM reparation WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        }
    }
    
    private Reparation mapResultSetToReparation(ResultSet rs) throws SQLException {
        Reparation reparation = new Reparation();
        reparation.setId(rs.getInt("id"));
        reparation.setTypeReparation(rs.getString("type_reparation"));
        reparation.setDescription(rs.getString("description"));
        reparation.setDateDebut(rs.getDate("date_debut").toLocalDate());
        Date dateFin = rs.getDate("date_fin");
        if (dateFin != null) reparation.setDateFin(dateFin.toLocalDate());
        reparation.setMontant(rs.getDouble("montant"));
        reparation.setAtelier(rs.getString("atelier"));
        reparation.setEtat(rs.getString("etat"));
        reparation.setIdVehicule(rs.getInt("id_vehicule"));
        return reparation;
    }
}