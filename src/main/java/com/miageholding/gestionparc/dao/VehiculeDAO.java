package com.miageholding.gestionparc.dao;

import com.miageholding.gestionparc.model.Vehicule;
import com.miageholding.gestionparc.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class VehiculeDAO {
    
    public int create(Vehicule vehicule) throws SQLException {
        String sql = "INSERT INTO vehicule (marque, modele, immatriculation, numero_serie, date_achat, date_mise_service, etat, kilometrage, type_carburant, date_derniere_revision, couleur, prix_achat, photo, observations) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, vehicule.getMarque());
            pstmt.setString(2, vehicule.getModele());
            pstmt.setString(3, vehicule.getImmatriculation());
            pstmt.setString(4, vehicule.getNumeroSerie());
            pstmt.setDate(5, vehicule.getDateAchat() != null ? Date.valueOf(vehicule.getDateAchat()) : null);
            pstmt.setDate(6, Date.valueOf(vehicule.getDateMiseService()));
            pstmt.setString(7, vehicule.getEtat());
            pstmt.setDouble(8, vehicule.getKilometrage());
            pstmt.setString(9, vehicule.getTypeCarburant());
            pstmt.setDate(10, vehicule.getDateDerniereRevision() != null ? Date.valueOf(vehicule.getDateDerniereRevision()) : null);
            pstmt.setString(11, vehicule.getCouleur());
            pstmt.setDouble(12, vehicule.getPrixAchat());
            pstmt.setBytes(13, vehicule.getPhoto());
            pstmt.setString(14, vehicule.getObservations());
            pstmt.executeUpdate();
            
            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        return 0;
    }
    
    public Optional<Vehicule> findById(int id) throws SQLException {
        String sql = "SELECT * FROM vehicule WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapResultSetToVehicule(rs));
                }
            }
        }
        return Optional.empty();
    }
    
    public Optional<Vehicule> findByImmatriculation(String immatriculation) throws SQLException {
        String sql = "SELECT * FROM vehicule WHERE immatriculation = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, immatriculation);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapResultSetToVehicule(rs));
                }
            }
        }
        return Optional.empty();
    }
    
    public List<Vehicule> findAll() throws SQLException {
        String sql = "SELECT * FROM vehicule ORDER BY marque, modele, immatriculation";
        List<Vehicule> vehicules = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                vehicules.add(mapResultSetToVehicule(rs));
            }
        }
        return vehicules;
    }
    
    public List<Vehicule> findByEtat(String etat) throws SQLException {
        String sql = "SELECT * FROM vehicule WHERE etat = ? ORDER BY marque, modele";
        List<Vehicule> vehicules = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, etat);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    vehicules.add(mapResultSetToVehicule(rs));
                }
            }
        }
        return vehicules;
    }
    
    public List<Vehicule> findDisponibles() throws SQLException {
        return findByEtat("DISPONIBLE");
    }
    
    public boolean update(Vehicule vehicule) throws SQLException {
        String sql = "UPDATE vehicule SET marque = ?, modele = ?, immatriculation = ?, numero_serie = ?, date_achat = ?, date_mise_service = ?, etat = ?, kilometrage = ?, type_carburant = ?, date_derniere_revision = ?, couleur = ?, prix_achat = ?, photo = ?, observations = ? WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, vehicule.getMarque());
            pstmt.setString(2, vehicule.getModele());
            pstmt.setString(3, vehicule.getImmatriculation());
            pstmt.setString(4, vehicule.getNumeroSerie());
            pstmt.setDate(5, vehicule.getDateAchat() != null ? Date.valueOf(vehicule.getDateAchat()) : null);
            pstmt.setDate(6, Date.valueOf(vehicule.getDateMiseService()));
            pstmt.setString(7, vehicule.getEtat());
            pstmt.setDouble(8, vehicule.getKilometrage());
            pstmt.setString(9, vehicule.getTypeCarburant());
            pstmt.setDate(10, vehicule.getDateDerniereRevision() != null ? Date.valueOf(vehicule.getDateDerniereRevision()) : null);
            pstmt.setString(11, vehicule.getCouleur());
            pstmt.setDouble(12, vehicule.getPrixAchat());
            pstmt.setBytes(13, vehicule.getPhoto());
            pstmt.setString(14, vehicule.getObservations());
            pstmt.setInt(15, vehicule.getId());
            return pstmt.executeUpdate() > 0;
        }
    }
    
    public boolean updateEtat(int id, String etat) throws SQLException {
        String sql = "UPDATE vehicule SET etat = ? WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, etat);
            pstmt.setInt(2, id);
            return pstmt.executeUpdate() > 0;
        }
    }
    
    public boolean updateKilometrage(int id, double kilometrage) throws SQLException {
        String sql = "UPDATE vehicule SET kilometrage = ? WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setDouble(1, kilometrage);
            pstmt.setInt(2, id);
            return pstmt.executeUpdate() > 0;
        }
    }
    
    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM vehicule WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        }
    }
    
    public int count() throws SQLException {
        String sql = "SELECT COUNT(*) FROM vehicule";
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        }
        return 0;
    }
    
    public int countByEtat(String etat) throws SQLException {
        String sql = "SELECT COUNT(*) FROM vehicule WHERE etat = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, etat);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        return 0;
    }
    
    private Vehicule mapResultSetToVehicule(ResultSet rs) throws SQLException {
        Vehicule vehicule = new Vehicule();
        vehicule.setId(rs.getInt("id"));
        vehicule.setMarque(rs.getString("marque"));
        vehicule.setModele(rs.getString("modele"));
        vehicule.setImmatriculation(rs.getString("immatriculation"));
        vehicule.setNumeroSerie(rs.getString("numero_serie"));
        Date dateAchat = rs.getDate("date_achat");
        if (dateAchat != null) vehicule.setDateAchat(dateAchat.toLocalDate());
        vehicule.setDateMiseService(rs.getDate("date_mise_service").toLocalDate());
        vehicule.setEtat(rs.getString("etat"));
        vehicule.setKilometrage(rs.getDouble("kilometrage"));
        vehicule.setTypeCarburant(rs.getString("type_carburant"));
        Date dateRevision = rs.getDate("date_derniere_revision");
        if (dateRevision != null) vehicule.setDateDerniereRevision(dateRevision.toLocalDate());
        vehicule.setCouleur(rs.getString("couleur"));
        vehicule.setPrixAchat(rs.getDouble("prix_achat"));
        vehicule.setPhoto(rs.getBytes("photo"));
        vehicule.setObservations(rs.getString("observations"));
        return vehicule;
    }
}