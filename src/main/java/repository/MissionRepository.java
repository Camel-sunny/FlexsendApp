package repository;

import entity.Mission;
import Util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MissionRepository {

    // CRUD de base

    public void save(Mission mission) {
        String sql = "INSERT INTO Missions(description, adresse_depart, adresse_arrivee, statut, client_id) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, mission.getDescription());
            stmt.setString(2, mission.getAdresseDepart());
            stmt.setString(3, mission.getAdresseArrivee());
            stmt.setString(4, mission.getStatut());
            stmt.setInt(5, mission.getClientId());
            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Mission findById(int id) {
        String sql = "SELECT * FROM Missions WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return mapToMission(rs);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Mission> findAll() {
        List<Mission> missions = new ArrayList<>();
        String sql = "SELECT * FROM Missions";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                missions.add(mapToMission(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return missions;
    }

    public void updateStatut(int id, String statut) {
        String sql = "UPDATE Missions SET statut=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, statut);
            stmt.setInt(2, id);
            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void delete(int id) {
        String sql = "DELETE FROM Missions WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Méthodes supplémentaires
    public List<Mission> findByClient(int clientId) {
        List<Mission> missions = new ArrayList<>();
        String sql = "SELECT * FROM Missions WHERE client_id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, clientId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                missions.add(mapToMission(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return missions;
    }

    public List<Mission> findByLivreur(int livreurId) {
        List<Mission> missions = new ArrayList<>();
        String sql = "SELECT * FROM Missions WHERE livreur_id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, livreurId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                missions.add(mapToMission(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return missions;
    }

    private Mission mapToMission(ResultSet rs) throws SQLException {
        Mission m = new Mission();
        m.setId(rs.getInt("id"));
        m.setDescription(rs.getString("description"));
        m.setAdresseDepart(rs.getString("adresse_depart"));
        m.setAdresseArrivee(rs.getString("adresse_arrivee"));
        m.setStatut(rs.getString("statut"));
        m.setClientId(rs.getInt("client_id"));
        m.setLivreurId((Integer) rs.getObject("livreur_id"));
        if (rs.getTimestamp("date_creation") != null) {
            m.setDateCreation(rs.getTimestamp("date_creation").toLocalDateTime());
        }
        return m;
    }
    // ➤ Créer une mission
public void ajouterMission(Mission mission) {
    String sql = "INSERT INTO Missions (client_id, description, adresse_depart, adresse_arrivee, statut) VALUES (?, ?, ?, ?, ?)";
    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setInt(1, mission.getClientId());
        stmt.setString(2, mission.getDescription());
        stmt.setString(3, mission.getAdresseDepart());
        stmt.setString(4, mission.getAdresseArrivee());
        stmt.setString(5, "EN_ATTENTE");
        stmt.executeUpdate();
    } catch (Exception e) {
        e.printStackTrace();
    }
}

// ➤ Assigner un livreur
public void assignerLivreur(int missionId, int livreurId) {
    String sql = "UPDATE Missions SET livreur_id=?, statut=? WHERE id=?";
    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setInt(1, livreurId);
        stmt.setString(2, "EN_COURS");
        stmt.setInt(3, missionId);
        stmt.executeUpdate();
    } catch (Exception e) {
        e.printStackTrace();
    }
}

// ➤ Terminer une mission
public void terminerMission(int missionId) {
    String sql = "UPDATE Missions SET statut=? WHERE id=?";
    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setString(1, "TERMINEE");
        stmt.setInt(2, missionId);
        stmt.executeUpdate();
    } catch (Exception e) {
        e.printStackTrace();
    }
}

public Mission getMissionById(int id) {
    String sql = "SELECT * FROM Missions WHERE id=?";
    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setInt(1, id);
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            return mapToMission(rs);
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return null;
}

}

