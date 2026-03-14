package models;

import interfaces.Affichable;

/**
 * Représente une matière enseignée dans l'établissement.
 */
public class Matiere implements Affichable {
    private String id;
    private String nom;
    private double coefficient;
    private String professeurId;

    public Matiere(String id, String nom, double coefficient, String professeurId) {
        this.id = id;
        this.nom = nom;
        this.coefficient = coefficient;
        this.professeurId = professeurId;
    }

    // Getters et Setters
    public String getId() { return id; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public double getCoefficient() { return coefficient; }
    public void setCoefficient(double coefficient) { this.coefficient = coefficient; }
    public String getProfesseurId() { return professeurId; }
    public void setProfesseurId(String professeurId) { this.professeurId = professeurId; }

    @Override
    public String[] getEnteteTableau() {
        return new String[]{"ID", "Nom", "Coefficient", "Professeur ID"};
    }

    @Override
    public Object[] getLignTableau() {
        return new Object[]{id, nom, coefficient, professeurId};
    }

    @Override
    public String toResume() {
        return nom + " (Coeff: " + coefficient + ")";
    }

    @Override
    public String toString() { return nom; }
}
