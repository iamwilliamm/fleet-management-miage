package com.miageholding.gestionparc.dao;

import com.miageholding.gestionparc.model.VisiteTechnique;
import com.miageholding.gestionparc.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class VisiteTechniqueDAO {
    
    public int create(VisiteTechnique visite) throws SQLException {
        String sql = "INSERT INTO visite_technique (date_prevue, date_realisee, resultat, montant, centre_controle, observations, id_vehicule, certifie_scan) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setDate(1, Date.valueOf(visite.getDatePrevue()));
            pstmt.setDate(2, visite.getDateRealisee() != null ? Date.valueOf(visite.getDateRealisee()) : null);
            pstmt.setString(3, visite.getResultat());
            pstmt.setDouble(4, visite.getMontant());
            pstmt.setString(5, visite.getCentreControle());
            pstmt.setString(6, visite.getObservations());
            pstmt.setInt(7, visite.getIdVehicule());
            pstmt.setBytes(8, visite.getCertifieScan());
            pstmt.executeUpdate();
            
            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        return 0;
    }
    
    public Optional<VisiteTechnique> findById(int id) throws SQLException {
        String sql = "SELECT * FROM visite_technique WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapResultSetToVisite(rs));
                }
            }
        }
        return Optional.empty();
    }
    
    public List<VisiteTechnique> findAll() throws SQLException {
        String sql = "SELECT * FROM visite_technique ORDER BY date_prevue DESC";
        List<VisiteTechnique> visites = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                visites.add(mapResultSetToVisite(rs));
            }
        }
        return visites;
    }
    
    public List<VisiteTechnique> findByVehicule(int idVehicule) throws SQLException {
        String sql = "SELECT * FROM visite_technique WHERE id_vehicule = ? ORDER BY date_prevue DESC";
        List<VisiteTechnique> visites = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idVehicule);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    visites.add(mapResultSetToVisite(rs));
                }
            }
        }
        return visites;
    }
    
    public List<VisiteTechnique> findEnRetard() throws SQLException {
        String sql = "SELECT * FROM visite_technique WHERE date_prevue < CURDATE() AND date_realisee IS NULL OR date_prevue < CURDATE() AND resultat IS NULL ORDER BY date_prevue";
        List<VisiteTechnique> visites = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                visites.add(mapResultSetToVisite(rs));
            }
        }
        return visites;
    }
    
    public boolean update(VisiteTechnique visite) throws SQLException {
        String sql = "UPDATE visite_technique SET date_prevue = ?, date_realisee = ?, resultat = ?, montant = ?, centre_controle = ?, observations = ?, id_vehicule = ?, certifie_scan = ? WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setDate(1, Date.valueOf(visite.getDatePrevue()));
            pstmt.setDate(2, visite.getDateRealisee() != null ? Date.valueOf(visite.getDateRealisee()) : null);
            pstmt.setString(3, visite.getResultat());
            pstmt.setDouble(4, visite.getMontant());
            pstmt.setString(5, visite.getCentreControle());
            pstmt.setString(6, visite.getObservations());
            pstmt.setInt(7, visite.getIdVehicule());
            pstmt.setBytes(8, visite.getCertifieScan());
            pstmt.setInt(9, visite.getId());
            return pstmt.executeUpdate() > 0;
        }
    }
    
    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM visite_technique WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        }
    }
    
    private VisiteTechnique mapResultSetToVisite(ResultSet rs) throws SQLException {
        VisiteTechnique visite = new VisiteTechnique();
        visite.setId(rs.getInt("id"));
        visite.setDatePrevue(rs.getDate("date_prevue").toLocalDate());
        Date dateRealisee = rs.getDate("date_realisee");
        if (dateRealisee != null) visite.setDateRealisee(dateRealisee.toLocalDate());
        visite.setResultat(rs.getString("resultat"));
        visite.setMontant(rs.getDouble("montant"));
        visite.setCentreControle(rs.getString("centre_controle"));
        visite.setObservations(rs.getString("observations"));
        visite.setIdVehicule(rs.getInt("id_vehicule"));
        visite.setCertifieScan(rs.getBytes("certifie_scan"));
        return visite;
    }
}