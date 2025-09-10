package service;

import entity.Mission;
import entity.Utilisateur;
import repository.MissionRepository;
import repository.UtilisateurRepository;

import java.util.List;

public class MissionService {
    private MissionRepository missionRepository;

    public MissionService() {
        this.missionRepository = new MissionRepository();
    }

    public void creerMission(Mission mission) {
        missionRepository.save(mission);
    }

    public Mission getMissionById(int id) {
        return missionRepository.findById(id);
    }

    public List<Mission> getAllMissions() {
        return missionRepository.findAll();
    }

    public void modifierStatut(int id, String statut) {
        missionRepository.updateStatut(id, statut);
    }

    public void supprimerMission(int id) {
        missionRepository.delete(id);
    }

    public List<Mission> getMissionsByClient(int clientId) {
        return missionRepository.findByClient(clientId);
    }

    public List<Mission> getMissionsByLivreur(int livreurId) {
        return missionRepository.findByLivreur(livreurId);
    }
   

public void accepterMission(int missionId, int livreurId) {
    missionRepository.assignerLivreur(missionId, livreurId);
    genererFacturePDF(missionId, livreurId); // PDF auto
}

public void terminerMission(int missionId) {
    missionRepository.terminerMission(missionId);
    // tu peux aussi regénérer un PDF final si besoin
}

// ➤ Génération de PDF
private void genererFacturePDF(int missionId, int livreurId) {
    Mission mission = missionRepository.getMissionById(missionId);
    UtilisateurRepository utilisateurRepository = new UtilisateurRepository();
    Utilisateur client = utilisateurRepository.getUtilisateurById(mission.getClientId());
    Utilisateur livreur = utilisateurRepository.getUtilisateurById(livreurId);

    try {
        String fileName = "facture_mission_" + missionId + ".pdf";
        com.itextpdf.text.Document document = new com.itextpdf.text.Document();
        com.itextpdf.text.pdf.PdfWriter.getInstance(document, new java.io.FileOutputStream(fileName));
        document.open();
        document.add(new com.itextpdf.text.Paragraph("FACTURE DE LIVRAISON"));
        document.add(new com.itextpdf.text.Paragraph("Mission ID : " + missionId));
        document.add(new com.itextpdf.text.Paragraph("Client : " + client.getNom() + " " + client.getPrenom()));
        document.add(new com.itextpdf.text.Paragraph("Livreur : " + livreur.getNom() + " " + livreur.getPrenom()));
        document.add(new com.itextpdf.text.Paragraph("Colis : " + mission.getDescription()));
        document.add(new com.itextpdf.text.Paragraph("Adresse départ : " + mission.getAdresseDepart()));
        document.add(new com.itextpdf.text.Paragraph("Adresse arrivée : " + mission.getAdresseArrivee()));
        document.add(new com.itextpdf.text.Paragraph("Statut : " + mission.getStatut()));
        document.close();
    } catch (Exception e) {
        e.printStackTrace();
    }
}




}

