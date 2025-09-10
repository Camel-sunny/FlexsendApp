package test;

import entity.Livreur;
import service.LivreurService;

public class MainLivreur {
    public static void main(String[] args) {
        LivreurService service = new LivreurService();

        try {
            // ✅ Test inscription
            Livreur livreur = new Livreur();
            livreur.setNom("Dump");
            livreur.setPrenom("Jean");
            livreur.setEmail("jean.dupont@example.com");
            livreur.setMotDePasse("1234");
            livreur.setTelephone("670000000");
            livreur.setStatut("DISPONIBLE");

            service.inscrire(livreur);
            System.out.println("Livreur inscrit avec succès ✅");

            // ✅ Test login
            Livreur logged = service.connecter("jean.dupont@example.com", "1234");
            if (logged != null) {
                System.out.println("Connexion réussie ✅ : " + logged.getNom() + " " + logged.getPrenom());
            } else {
                System.out.println("Échec de connexion ❌");
            }

            // ✅ Lister tous les livreurs
            System.out.println("Liste des livreurs en BD : ");
            for (Livreur l : service.listerTous()) {
                System.out.println("- " + l.getNom() + " (" + l.getEmail() + ")");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
