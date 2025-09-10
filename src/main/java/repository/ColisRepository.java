package repository;

import entity.Colis;
import Util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ColisRepository {

    // ➤ Ajouter un colis
    public void create(Colis colis) {
        String sql = "INSERT INTO colis (mission_id, description, poids, longueur, largeur, hauteur, valeur, statut) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, colis.getMissionId());
            ps.setString(2, colis.getDescription());
            ps.setDouble(3, colis.getPoids());
            ps.setDouble(4, colis.getLongueur());
            ps.setDouble(5, colis.getLargeur());
            ps.setDouble(6, colis.getHauteur());
            ps.setDouble(7, colis.getValeur());
            ps.setString(8, colis.getStatut() != null ? colis.getStatut() : "PREPARE");
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ➤ Lire un colis par ID
    public Colis findById(int id) {
        String sql = "SELECT * FROM colis WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return mapColis(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // ➤ Lister tous les colis
    public List<Colis> findAll() {
        List<Colis> list = new ArrayList<>();
        String sql = "SELECT * FROM colis";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(mapColis(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // ➤ Mettre à jour un colis
    public void update(Colis colis) {
        String sql = "UPDATE colis SET description=?, poids=?, longueur=?, largeur=?, hauteur=?, valeur=?, statut=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, colis.getDescription());
            ps.setDouble(2, colis.getPoids());
            ps.setDouble(3, colis.getLongueur());
            ps.setDouble(4, colis.getLargeur());
            ps.setDouble(5, colis.getHauteur());
            ps.setDouble(6, colis.getValeur());
            ps.setString(7, colis.getStatut());
            ps.setInt(8, colis.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ➤ Supprimer un colis
    public void delete(int id) {
        String sql = "DELETE FROM colis WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ➤ Mapper ResultSet → Colis
    private Colis mapColis(ResultSet rs) throws SQLException {
        Colis c = new Colis();
        c.setId(rs.getInt("id"));
        c.setMissionId(rs.getInt("mission_id"));
        c.setDescription(rs.getString("description"));
        c.setPoids(rs.getDouble("poids"));
        c.setLongueur(rs.getDouble("longueur"));
        c.setLargeur(rs.getDouble("largeur"));
        c.setHauteur(rs.getDouble("hauteur"));
        c.setValeur(rs.getDouble("valeur"));
        c.setStatut(rs.getString("statut"));
        c.setDateCreation(rs.getTimestamp("date_creation"));
        return c;
    }
}
        

