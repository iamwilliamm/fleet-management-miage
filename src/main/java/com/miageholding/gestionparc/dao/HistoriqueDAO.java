package com.miageholding.gestionparc.dao;

import com.miageholding.gestionparc.model.Historique;
import com.miageholding.gestionparc.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HistoriqueDAO {
    
    public int create(Historique historique) throws SQLException {
        String sql = "INSERT INTO historique (operation, table_modifiee, id_entite, old_value, new_value, date_operation, id_utilisateur) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, historique.getOperation());
            pstmt.setString(2, historique.getTableModifiee());
            pstmt.setInt(3, historique.getIdEntite());
            pstmt.setString(4, historique.getOldValue());
            pstmt.setString(5, historique.getNewValue());
            pstmt.setTimestamp(6, Timestamp.valueOf(historique.getDateOperation()));
            pstmt.setInt(7, historique.getIdUtilisateur());
            pstmt.executeUpdate();
            
            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        return 0;
    }
    
    public List<Historique> findAll() throws SQLException {
        String sql = "SELECT * FROM historique ORDER BY date_operation DESC";
        List<Historique> historiques = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                historiques.add(mapResultSetToHistorique(rs));
            }
        }
        return historiques;
    }
    
    public List<Historique> findByTable(String tableModifiee) throws SQLException {
        String sql = "SELECT * FROM historique WHERE table_modifiee = ? ORDER BY date_operation DESC";
        List<Historique> historiques = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, tableModifiee);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    historiques.add(mapResultSetToHistorique(rs));
                }
            }
        }
        return historiques;
    }
    
    public List<Historique> findByEntite(String tableModifiee, int idEntite) throws SQLException {
        String sql = "SELECT * FROM historique WHERE table_modifiee = ? AND id_entite = ? ORDER BY date_operation DESC";
        List<Historique> historiques = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, tableModifiee);
            pstmt.setInt(2, idEntite);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    historiques.add(mapResultSetToHistorique(rs));
                }
            }
        }
        return historiques;
    }
    
    private Historique mapResultSetToHistorique(ResultSet rs) throws SQLException {
        Historique historique = new Historique();
        historique.setId(rs.getInt("id"));
        historique.setOperation(rs.getString("operation"));
        historique.setTableModifiee(rs.getString("table_modifiee"));
        historique.setIdEntite(rs.getInt("id_entite"));
        historique.setOldValue(rs.getString("old_value"));
        historique.setNewValue(rs.getString("new_value"));
        historique.setDateOperation(rs.getTimestamp("date_operation").toLocalDateTime());
        historique.setIdUtilisateur(rs.getInt("id_utilisateur"));
        return historique;
    }
}