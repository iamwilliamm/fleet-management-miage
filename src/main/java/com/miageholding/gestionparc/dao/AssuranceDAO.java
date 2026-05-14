package com.miageholding.gestionparc.dao;

import com.miageholding.gestionparc.model.Assurance;
import com.miageholding.gestionparc.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AssuranceDAO {
    
    public int create(Assurance assurance) throws SQLException {
        String sql = "INSERT INTO assurance (type_assurance, assureur, numero_police, date_debut, date_fin, montant, id_vehicule, document_scan, date_creation) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, assurance.getTypeAssurance());
            pstmt.setString(2, assurance.getAssureur());
            pstmt.setString(3, assurance.getNumeroPolice());
            pstmt.setDate(4, Date.valueOf(assurance.getDateDebut()));
            pstmt.setDate(5, Date.valueOf(assurance.getDateFin()));
            pstmt.setDouble(6, assurance.getMontant());
            pstmt.setInt(7, assurance.getIdVehicule());
            pstmt.setBytes(8, assurance.getDocumentScan());
            pstmt.setDate(9, Date.valueOf(assurance.getDateCreation()));
            pstmt.executeUpdate();
            
            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        return 0;
    }
    
    public Optional<Assurance> findById(int id) throws SQLException {
        String sql = "SELECT * FROM assurance WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapResultSetToAssurance(rs));
                }
            }
        }
        return Optional.empty();
    }
    
    public Optional<Assurance> findByVehicule(int idVehicule) throws SQLException {
        String sql = "SELECT * FROM assurance WHERE id_vehicule = ? ORDER BY date_fin DESC LIMIT 1";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idVehicule);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapResultSetToAssurance(rs));
                }
            }
        }
        return Optional.empty();
    }
    
    public List<Assurance> findAll() throws SQLException {
        String sql = "SELECT * FROM assurance ORDER BY date_fin DESC";
        List<Assurance> assurances = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                assurances.add(mapResultSetToAssurance(rs));
            }
        }
        return assurances;
    }
    
    public boolean update(Assurance assurance) throws SQLException {
        String sql = "UPDATE assurance SET type_assurance = ?, assureur = ?, numero_police = ?, date_debut = ?, date_fin = ?, montant = ?, id_vehicule = ?, document_scan = ? WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, assurance.getTypeAssurance());
            pstmt.setString(2, assurance.getAssureur());
            pstmt.setString(3, assurance.getNumeroPolice());
            pstmt.setDate(4, Date.valueOf(assurance.getDateDebut()));
            pstmt.setDate(5, Date.valueOf(assurance.getDateFin()));
            pstmt.setDouble(6, assurance.getMontant());
            pstmt.setInt(7, assurance.getIdVehicule());
            pstmt.setBytes(8, assurance.getDocumentScan());
            pstmt.setInt(9, assurance.getId());
            return pstmt.executeUpdate() > 0;
        }
    }
    
    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM assurance WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        }
    }
    
    private Assurance mapResultSetToAssurance(ResultSet rs) throws SQLException {
        Assurance assurance = new Assurance();
        assurance.setId(rs.getInt("id"));
        assurance.setTypeAssurance(rs.getString("type_assurance"));
        assurance.setAssureur(rs.getString("assonneur"));
        assurance.setNumeroPolice(rs.getString("numero_police"));
        assurance.setDateDebut(rs.getDate("date_debut").toLocalDate());
        assurance.setDateFin(rs.getDate("date_fin").toLocalDate());
        assurance.setMontant(rs.getDouble("montant"));
        assurance.setIdVehicule(rs.getInt("id_vehicule"));
        assurance.setDocumentScan(rs.getBytes("document_scan"));
        assurance.setDateCreation(rs.getDate("date_creation").toLocalDate());
        return assurance;
    }
}