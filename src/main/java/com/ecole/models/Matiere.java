package com.ecole.models;

import java.util.UUID;

/**
 * Classe représentant une matière / module
 */
public class Matiere {

    private String id;
    private String nom;
    private int coefficient;
    private String professeurId;
    private String classe;

    public Matiere(String nom, int coefficient, String professeurId, String classe) {
        this.id = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.nom = nom;
        this.coefficient = coefficient;
        this.professeurId = professeurId;
        this.classe = classe;
    }

    public Matiere(String id, String nom, int coefficient, String professeurId, String classe) {
        this.id = id;
        this.nom = nom;
        this.coefficient = coefficient;
        this.professeurId = professeurId;
        this.classe = classe;
    }

    public String getId()                  { return id; }
    public String getNom()                 { return nom; }
    public void setNom(String n)           { this.nom = n; }
    public int getCoefficient()            { return coefficient; }
    public void setCoefficient(int c)      { this.coefficient = c; }
    public String getProfesseurId()        { return professeurId; }
    public void setProfesseurId(String p)  { this.professeurId = p; }
    public String getClasse()              { return classe; }
    public void setClasse(String c)        { this.classe = c; }

    @Override public String toString()     { return nom; }
}
