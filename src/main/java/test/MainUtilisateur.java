package test;

import entity.Utilisateur;
import service.UtilisateurService;

public class MainUtilisateur {
    public static void main(String[] args) {
        UtilisateurService service = new UtilisateurService();

        Utilisateur u = new Utilisateur();
        u.setNom("Alice");
        u.setEmail("alice@example.com");
        u.setMotDePasse("pass123");
        u.setTelephone("123456789");
        u.setAdresse("Yaoundé");
        u.setRole("client");

        try {
            service.inscrireUtilisateur(u);
            System.out.println("✅ Utilisateur inscrit avec succès !");
        } catch (Exception e) {
            System.out.println("❌ Erreur inscription : " + e.getMessage());
        }

        // Test login
        Utilisateur connecte = service.login("alice@example.com", "pass123");
        if (connecte != null) {
            System.out.println("✅ Connexion réussie : " + connecte.getNom());
        } else {
            System.out.println("❌ Connexion échouée.");
        }

        // 🔹 3. Voir profil
        Utilisateur profil = service.getUtilisateurById(1);
        if (profil != null) {
            System.out.println("Profil récupéré: " + profil.getNom() + " (" + profil.getEmail() + ")");
        } else {
            System.out.println("❌ Profil non trouvé.");
        }

        // 🔹 4. Modifier profil
        if (profil != null) {
            profil.setNom("Alice Modifié");
            profil.setMotDePasse("newpass");
            boolean updated = service.updateUtilisateur(profil);
            System.out.println("Profil mis à jour ? " + updated);
        }
    // 5. Supprimer profil
    boolean deleted = service.deleteUtilisateur(1);
    System.out.println("Profil supprimé ? " + deleted);
    }
}

