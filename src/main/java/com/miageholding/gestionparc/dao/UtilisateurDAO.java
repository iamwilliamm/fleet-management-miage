package com.miageholding.gestionparc.dao;

import com.miageholding.gestionparc.model.Utilisateur;
import com.miageholding.gestionparc.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UtilisateurDAO {
    
    public int create(Utilisateur utilisateur) throws SQLException {
        String sql = "INSERT INTO utilisateur (nom, prenom, email, login, mot_de_passe, privilege, date_creation, actif) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, utilisateur.getNom());
            pstmt.setString(2, utilisateur.getPrenom());
            pstmt.setString(3, utilisateur.getEmail());
            pstmt.setString(4, utilisateur.getLogin());
            pstmt.setString(5, utilisateur.getMotDePasse());
            pstmt.setString(6, utilisateur.getPrivilege());
            pstmt.setDate(7, Date.valueOf(utilisateur.getDateCreation()));
            pstmt.setBoolean(8, utilisateur.isActif());
            pstmt.executeUpdate();
            
            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        return 0;
    }
    
    public Optional<Utilisateur> findById(int id) throws SQLException {
        String sql = "SELECT * FROM utilisateur WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapResultSetToUtilisateur(rs));
                }
            }
        }
        return Optional.empty();
    }
    
    public Optional<Utilisateur> findByLogin(String login) throws SQLException {
        String sql = "SELECT * FROM utilisateur WHERE login = ? AND actif = TRUE";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, login);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapResultSetToUtilisateur(rs));
                }
            }
        }
        return Optional.empty();
    }
    
    public List<Utilisateur> findAll() throws SQLException {
        String sql = "SELECT * FROM utilisateur ORDER BY nom, prenom";
        List<Utilisateur> utilisateurs = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                utilisateurs.add(mapResultSetToUtilisateur(rs));
            }
        }
        return utilisateurs;
    }
    
    public List<Utilisateur> findByPrivilege(String privilege) throws SQLException {
        String sql = "SELECT * FROM utilisateur WHERE privilege = ? ORDER BY nom, prenom";
        List<Utilisateur> utilisateurs = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, privilege);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    utilisateurs.add(mapResultSetToUtilisateur(rs));
                }
            }
        }
        return utilisateurs;
    }
    
    public boolean update(Utilisateur utilisateur) throws SQLException {
        String sql = "UPDATE utilisateur SET nom = ?, prenom = ?, email = ?, login = ?, mot_de_passe = ?, privilege = ?, actif = ? WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, utilisateur.getNom());
            pstmt.setString(2, utilisateur.getPrenom());
            pstmt.setString(3, utilisateur.getEmail());
            pstmt.setString(4, utilisateur.getLogin());
            pstmt.setString(5, utilisateur.getMotDePasse());
            pstmt.setString(6, utilisateur.getPrivilege());
            pstmt.setBoolean(7, utilisateur.isActif());
            pstmt.setInt(8, utilisateur.getId());
            return pstmt.executeUpdate() > 0;
        }
    }
    
    public boolean updatePassword(int id, String newPassword) throws SQLException {
        String sql = "UPDATE utilisateur SET mot_de_passe = ? WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, newPassword);
            pstmt.setInt(2, id);
            return pstmt.executeUpdate() > 0;
        }
    }
    
    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM utilisateur WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        }
    }
    
    public boolean authenticate(String login, String motDePasse) throws SQLException {
        String sql = "SELECT mot_de_passe FROM utilisateur WHERE login = ? AND actif = TRUE";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, login);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    String storedPassword = rs.getString("mot_de_passe");
                    return storedPassword.equals(motDePasse);
                }
            }
        }
        return false;
    }
    
    private Utilisateur mapResultSetToUtilisateur(ResultSet rs) throws SQLException {
        Utilisateur utilisateur = new Utilisateur();
        utilisateur.setId(rs.getInt("id"));
        utilisateur.setNom(rs.getString("nom"));
        utilisateur.setPrenom(rs.getString("prenom"));
        utilisateur.setEmail(rs.getString("email"));
        utilisateur.setLogin(rs.getString("login"));
        utilisateur.setMotDePasse(rs.getString("mot_de_passe"));
        utilisateur.setPrivilege(rs.getString("privilege"));
        utilisateur.setDateCreation(rs.getDate("date_creation").toLocalDate());
        utilisateur.setActif(rs.getBoolean("actif"));
        return utilisateur;
    }
}