package com.ecole.models;

/**
 * Classe représentant une note attribuée à un étudiant
 */
public class Note {

    private String matiereId;
    private String matiere;
    private double valeur;
    private double coefficient;
    private String etudiantId;
    private String type; // Contrôle, Examen, TP, etc.

    public Note(String matiereId, String matiere, double valeur, double coefficient,
                String etudiantId, String type) {
        this.matiereId  = matiereId;
        this.matiere    = matiere;
        this.valeur     = valeur;
        this.coefficient= coefficient;
        this.etudiantId = etudiantId;
        this.type       = type;
    }

    public String getMatiereId()          { return matiereId; }
    public String getMatiere()            { return matiere; }
    public double getValeur()             { return valeur; }
    public void setValeur(double v)       { this.valeur = v; }
    public double getCoefficient()        { return coefficient; }
    public void setCoefficient(double c)  { this.coefficient = c; }
    public String getEtudiantId()         { return etudiantId; }
    public String getType()               { return type; }
    public void setType(String t)         { this.type = t; }
}
