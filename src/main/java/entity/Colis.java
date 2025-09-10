package entity;

import java.sql.Timestamp;

public class Colis {
    private int id;
    private int missionId;
    private String description;
    private double poids;
    private double longueur;
    private double largeur;
    private double hauteur;
    private double valeur;
    private String statut; // PREPARE, EN_TRANSIT, LIVRE
    private Timestamp dateCreation;

    // Getters & Setters
    public int getId() {
         return id; 
        }
    public void setId(int id) {
         this.id = id; 
        }

    public int getMissionId() {
         return missionId; 
        }
    public void setMissionId(int missionId) {
         this.missionId = missionId; 
        }

    public String getDescription() {
         return description; 
        }
    public void setDescription(String description) {
         this.description = description; 
        }

    public double getPoids() {
         return poids; 
        }
    public void setPoids(double poids) {
         this.poids = poids; 
        }

    public double getLongueur() {
         return longueur; 
        }
    public void setLongueur(double longueur) {
         this.longueur = longueur; 
        }

    public double getLargeur() {
         return largeur; 
        }
    public void setLargeur(double largeur) {
         this.largeur = largeur; 
        }

    public double getHauteur() {
         return hauteur; 
        }
    public void setHauteur(double hauteur) {
         this.hauteur = hauteur; 
        }

    public double getValeur() {
         return valeur; 
        }
    public void setValeur(double valeur) {
         this.valeur = valeur; 
        }

    public String getStatut() {
         return statut; 
        }
    public void setStatut(String statut) {
         this.statut = statut; 
        }

    public Timestamp getDateCreation() {
         return dateCreation; 
        }
    public void setDateCreation(Timestamp dateCreation) {
         this.dateCreation = dateCreation; 
        }
}

