package models;

import interfaces.Affichable;
import interfaces.Personne;

/**
 * Représente un professeur dans le système scolaire.
 * Implémente l'interface Personne pour le polymorphisme.
 */
public class Professeur implements Personne, Affichable {
    private String id;
    private String nom;
    private String prenom;
    private String specialite;
    private String email;

    public Professeur(String id, String nom, String prenom, String specialite, String email) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.specialite = specialite;
        this.email = email;
    }

    // Implémentation de l'interface Personne
    @Override public String getId() { return id; }
    @Override public String getNom() { return nom; }
    @Override public String getPrenom() { return prenom; }
    @Override public String getNomComplet() { return prenom + " " + nom; }
    @Override public String getRole() { return "Professeur"; }

    // Getters / Setters supplémentaires
    public void setNom(String nom) { this.nom = nom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public String getSpecialite() { return specialite; }
    public void setSpecialite(String specialite) { this.specialite = specialite; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    // Implémentation de l'interface Affichable
    @Override
    public String[] getEnteteTableau() {
        return new String[]{"ID", "Nom", "Prénom", "Spécialité", "Email"};
    }

    @Override
    public Object[] getLignTableau() {
        return new Object[]{id, nom, prenom, specialite, email};
    }

    @Override
    public String toResume() {
        return getNomComplet() + " - " + specialite;
    }

    @Override
    public String toString() { return getNomComplet(); }
}
