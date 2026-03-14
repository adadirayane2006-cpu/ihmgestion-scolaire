package com.ecole.models;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe Professeur - étend Personne
 */
public class Professeur extends Personne {

    private String specialite;
    private String grade;
    private List<String> matieresEnseignees;

    public Professeur(String nom, String prenom, String email,
                      String telephone, String specialite, String grade) {
        super(nom, prenom, email, telephone);
        this.specialite = specialite;
        this.grade = grade;
        this.matieresEnseignees = new ArrayList<>();
    }

    public Professeur(String id, String nom, String prenom, String email,
                      String telephone, String specialite, String grade) {
        super(id, nom, prenom, email, telephone);
        this.specialite = specialite;
        this.grade = grade;
        this.matieresEnseignees = new ArrayList<>();
    }

    public void ajouterMatiere(String matiere) {
        if (!matieresEnseignees.contains(matiere)) {
            matieresEnseignees.add(matiere);
        }
    }

    @Override
    public void afficherInfo() {
        System.out.println("PROF | " + getNomComplet() + " | " + specialite + " | " + grade);
    }

    public String getSpecialite()                     { return specialite; }
    public void setSpecialite(String s)               { this.specialite = s; }
    public String getGrade()                          { return grade; }
    public void setGrade(String g)                    { this.grade = g; }
    public List<String> getMatieresEnseignees()       { return matieresEnseignees; }
}
