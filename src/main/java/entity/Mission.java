package entity;

import java.time.LocalDateTime;

public class Mission {
    private int id;
    private String description;
    private String adresseDepart;
    private String adresseArrivee;
    private String statut;
    private int clientId;
    private Integer livreurId;
    private LocalDateTime dateCreation;

    public Mission() {}

    public Mission(String description, String adresseDepart, String adresseArrivee, String statut, int clientId) {
        this.description = description;
        this.adresseDepart = adresseDepart;
        this.adresseArrivee = adresseArrivee;
        this.statut = statut;
        this.clientId = clientId;
    }

    // Getters et setters
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    public String getAdresseDepart() {
        return adresseDepart;
    }
    public void setAdresseDepart(String adresseDepart) {
        this.adresseDepart = adresseDepart;
    }

    public String getAdresseArrivee() {
        return adresseArrivee;
    }
    public void setAdresseArrivee(String adresseArrivee) {
        this.adresseArrivee = adresseArrivee;
    }

    public String getStatut() {
        return statut;
    }
    public void setStatut(String statut) {
        this.statut = statut;
    }

    public int getClientId() {
        return clientId;
    }
    public void setClientId(int clientId) {
        this.clientId = clientId;
    }

    public Integer getLivreurId() {
        return livreurId;
    }
    public void setLivreurId(Integer livreurId) {
        this.livreurId = livreurId;
    }

    public LocalDateTime getDateCreation() {
        return dateCreation;
    }
    public void setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
    }

    public void setIdClient(int int1) {
        this.clientId = int1;
    }

    public void setIdLivreur(int int1) {
        this.livreurId = int1;
        throw new UnsupportedOperationException("Unimplemented method 'setIdLivreur'");
    }
}
