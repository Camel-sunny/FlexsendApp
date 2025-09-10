package test;

import entity.Mission;
import service.MissionService;

import java.util.List;

public class MainMission {
    public static void main(String[] args) {
        MissionService missionService = new MissionService();

        // Création d'une mission
        Mission mission = new Mission(
                "Livraison documents",
                "Douala Bonapriso",
                "Yaoundé Centre",
                "EN_ATTENTE",
                1 // ID du client
        );
        missionService.creerMission(mission);
        System.out.println("Mission créée avec succès !");

        // Affichage de toutes les missions
        List<Mission> missions = missionService.getAllMissions();
        System.out.println("\nListe des missions :");
        for (Mission m : missions) {
            System.out.println("ID: " + m.getId() + 
                               " | Desc: " + m.getDescription() +
                               " | Statut: " + m.getStatut());
        }

        // Modifier statut
        if (!missions.isEmpty()) {
            int missionId = missions.get(0).getId();
            missionService.modifierStatut(missionId, "EN_COURS");
            System.out.println("\nMission " + missionId + " mise à jour en EN_COURS.");
        }

        // Suppression
        if (!missions.isEmpty()) {
            int missionId = missions.get(0).getId();
            missionService.supprimerMission(missionId);
            System.out.println("\nMission " + missionId + " supprimée.");
        }
    }
}

