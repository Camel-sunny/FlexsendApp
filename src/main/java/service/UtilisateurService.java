package service;

import java.util.List;

import entity.Utilisateur;
import repository.UtilisateurRepository;

public class UtilisateurService {
    private UtilisateurRepository utilisateurRepository;

    public UtilisateurService() {
        this.utilisateurRepository = new UtilisateurRepository();
    }

    public void inscrireUtilisateur(Utilisateur utilisateur) {
        // exemple règle métier : email obligatoire
        if (utilisateur.getEmail() == null || utilisateur.getEmail().isEmpty()) {
            throw new IllegalArgumentException("L'email est obligatoire !");
        }
        if (utilisateurRepository.trouverParEmail(utilisateur.getEmail()) != null) {
            throw new IllegalArgumentException("L'email est déjà utilisé !");
        }
        utilisateurRepository.ajouter(utilisateur);
    }

    public Utilisateur login(String email, String motDePasse) {
    return utilisateurRepository.connecter(email, motDePasse);
}


    public List<Utilisateur> listerUtilisateurs() {
        return utilisateurRepository.lister();
    }
    public Utilisateur getUtilisateurById(int id) {
    return utilisateurRepository.getUtilisateurById(id);
}

public boolean updateUtilisateur(Utilisateur utilisateur) {
    return utilisateurRepository.updateUtilisateur(utilisateur);
}

public boolean deleteUtilisateur(int id) {
    return utilisateurRepository.deleteUtilisateur(id);
}   
}
