package service;

import entity.Livreur;
import entity.Mission;
import repository.LivreurRepository;
import repository.MissionRepository;

import java.sql.SQLException;
import java.util.stream.Collectors;
import java.util.List;

public class LivreurService {
    private LivreurRepository repository = new LivreurRepository();
    private MissionRepository Repository = new MissionRepository();

    // ✅ CRUD
    public void inscrire(Livreur livreur) throws SQLException {
        repository.create(livreur);
    }

    public Livreur trouverParId(int id) throws SQLException {
        return repository.findById(id);
    }

    public Livreur trouverParEmail(String email) throws SQLException {
        return repository.findByEmail(email);
    }

    public List<Livreur> listerTous() throws SQLException {
        return repository.findAll();
    }

    public void modifier(Livreur livreur) throws SQLException {
        repository.update(livreur);
    }

    public void supprimer(int id) throws SQLException {
        repository.delete(id);
    }

    // ✅ EXTRA
    public Livreur connecter(String email, String motDePasse) throws SQLException {
        return repository.login(email, motDePasse);
    }

    public void changerStatut(int id, String statut) throws SQLException {
        repository.updateStatut(id, statut);
    }
    // ✅ Accepter une mission
    public void accepterMission(int missionId, int livreurId) throws SQLException {
        Repository.updateStatut(livreurId, "OCCUPE");
    }

    public List<Mission> getMissionsByLivreur(int livreurId) {
        return Repository.findAll().stream()
                .filter(m -> m.getLivreurId() != null && m.getLivreurId() == livreurId)
                .collect(Collectors.toList());
    }


}
