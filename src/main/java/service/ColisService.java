package service;

import entity.Colis;
import repository.ColisRepository;

import java.util.List;
import java.util.stream.Collectors;

public class ColisService {

    private ColisRepository colisRepository;

    public ColisService() {
        this.colisRepository = new ColisRepository();
    }

    // ➤ Créer un colis
    public void creerColis(Colis colis) {
        if (colis.getMissionId() <= 0) {
            throw new IllegalArgumentException("Le colis doit être lié à une mission existante.");
        }
        colisRepository.create(colis);
    }

    // ➤ Modifier un colis
    public void modifierColis(Colis colis) {
        if (colis.getId() <= 0) {
            throw new IllegalArgumentException("ID de colis invalide.");
        }
        colisRepository.update(colis);
    }

    // ➤ Supprimer un colis
    public void supprimerColis(int id) {
        colisRepository.delete(id);
    }

    // ➤ Récupérer un colis par ID
    public Colis getColisById(int id) {
        return colisRepository.findById(id);
    }

    // ➤ Lister tous les colis
    public List<Colis> listerTousColis() {
        return colisRepository.findAll();
    }

    // ➤ Lister les colis d’une mission spécifique
    public List<Colis> getColisByMission(int missionId) {
        return colisRepository.findAll().stream()
                .filter(c -> c.getMissionId() == missionId)
                .collect(Collectors.toList());
    }

    // ➤ Mettre à jour le statut d’un colis
    public void mettreAJourStatut(int id, String statut) {
        Colis colis = colisRepository.findById(id);
        if (colis != null) {
            colis.setStatut(statut);
            colisRepository.update(colis);
        }
    }
}

