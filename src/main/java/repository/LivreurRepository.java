package repository;

import entity.Livreur;
import entity.Mission;
import Util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LivreurRepository {

    // ✅ CREATE : ajouter un livreur
    public void create(Livreur livreur) throws SQLException {
        String sql = "INSERT INTO livreurs (nom, prenom, email, mot_de_passe, telephone, statut) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, livreur.getNom());
            ps.setString(2, livreur.getPrenom());
            ps.setString(3, livreur.getEmail());
            ps.setString(4, livreur.getMotDePasse());
            ps.setString(5, livreur.getTelephone());
            ps.setString(6, livreur.getStatut());
            ps.executeUpdate();
        }
    }

    // ✅ READ : récupérer par ID
    public Livreur findById(int id) throws SQLException {
        String sql = "SELECT * FROM livreurs WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapLivreur(rs);
                }
            }
        }
        return null;
    }

    // ✅ READ : récupérer par email
    public Livreur findByEmail(String email) throws SQLException {
        String sql = "SELECT * FROM livreurs WHERE email=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapLivreur(rs);
                }
            }
        }
        return null;
    }

    // ✅ READ : tous les livreurs
    public List<Livreur> findAll() throws SQLException {
        List<Livreur> livreurs = new ArrayList<>();
        String sql = "SELECT * FROM livreurs";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                livreurs.add(mapLivreur(rs));
            }
        }
        return livreurs;
    }

    // ✅ UPDATE : modifier un livreur
    public void update(Livreur livreur) throws SQLException {
        String sql = "UPDATE livreurs SET nom=?, prenom=?, email=?, mot_de_passe=?, telephone=?, statut=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, livreur.getNom());
            ps.setString(2, livreur.getPrenom());
            ps.setString(3, livreur.getEmail());
            ps.setString(4, livreur.getMotDePasse());
            ps.setString(5, livreur.getTelephone());
            ps.setString(6, livreur.getStatut());
            ps.setInt(7, livreur.getId());
            ps.executeUpdate();
        }
    }

    // ✅ DELETE : supprimer un livreur
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM livreurs WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    // ✅ EXTRA : authentification
    public Livreur login(String email, String motDePasse) throws SQLException {
        String sql = "SELECT * FROM livreurs WHERE email=? AND mot_de_passe=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            ps.setString(2, motDePasse);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapLivreur(rs);
                }
            }
        }
        return null;
    }

    // ✅ EXTRA : mettre à jour le statut du livreur
    public void updateStatut(int id, String statut) throws SQLException {
        String sql = "UPDATE livreurs SET statut=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, statut);
            ps.setInt(2, id);
            ps.executeUpdate();
        }
    }

    // ✅ Mapper ResultSet → Objet Livreur
    private Livreur mapLivreur(ResultSet rs) throws SQLException {
        Livreur livreur = new Livreur();
        livreur.setId(rs.getInt("id"));
        livreur.setNom(rs.getString("nom"));
        livreur.setPrenom(rs.getString("prenom"));
        livreur.setEmail(rs.getString("email"));
        livreur.setMotDePasse(rs.getString("mot_de_passe"));
        livreur.setTelephone(rs.getString("telephone"));
        livreur.setStatut(rs.getString("statut"));
        livreur.setDateCreation(rs.getTimestamp("date_creation"));
        return livreur;
    }
    // ✅ Récupérer toutes les missions assignées à un livreur
public List<Mission> findMissionsByLivreur(int idLivreur) throws SQLException {
    List<Mission> missions = new ArrayList<>();
    String sql = "SELECT * FROM Missions WHERE id_livreur = ?";
    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, idLivreur);
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Mission mission = new Mission();
                mission.setId(rs.getInt("id"));
                mission.setDescription(rs.getString("description"));
                mission.setAdresseDepart(rs.getString("adresse_depart"));
                mission.setAdresseArrivee(rs.getString("adresse_arrivee"));
                mission.setStatut(rs.getString("statut"));
                // Conversion du Timestamp SQL en LocalDateTime Java
                Timestamp ts = rs.getTimestamp("date_creation");
                if (ts != null) {
                    mission.setDateCreation(ts.toLocalDateTime());
                } else {
                    mission.setDateCreation(null);
                }
                mission.setIdClient(rs.getInt("id_client"));
                mission.setIdLivreur(rs.getInt("id_livreur"));
                missions.add(mission);
            }
        }
    }
    return missions;
}

// ✅ Associer une mission à un livreur (accepter mission)
public void assignMissionToLivreur(int idMission, int idLivreur) throws SQLException {
    String sql = "UPDATE Missions SET id_livreur = ?, statut = 'EN_COURS' WHERE id = ?";
    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, idLivreur);
        ps.setInt(2, idMission);
        ps.executeUpdate();
    }
}






}
