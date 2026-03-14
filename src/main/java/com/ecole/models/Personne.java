package com.ecole.models;

import com.ecole.interfaces.IPersonne;
import java.util.UUID;

/**
 * Classe abstraite représentant une personne
 * Implémente l'interface IPersonne
 */
public abstract class Personne implements IPersonne {

    protected String id;
    protected String nom;
    protected String prenom;
    protected String email;
    protected String telephone;

    public Personne(String nom, String prenom, String email, String telephone) {
        this.id = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.telephone = telephone;
    }

    public Personne(String id, String nom, String prenom, String email, String telephone) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.telephone = telephone;
    }

    @Override public String getId()       { return id; }
    @Override public String getNom()      { return nom; }
    @Override public String getPrenom()   { return prenom; }
    @Override public String getEmail()    { return email; }
    @Override public String getNomComplet() { return prenom + " " + nom; }

    public String getTelephone() { return telephone; }

    public void setNom(String nom)           { this.nom = nom; }
    public void setPrenom(String prenom)     { this.prenom = prenom; }
    public void setEmail(String email)       { this.email = email; }
    public void setTelephone(String tel)     { this.telephone = tel; }

    @Override
    public void afficherInfo() {
        System.out.println("ID: " + id + " | " + getNomComplet() + " | " + email);
    }

    @Override
    public String toString() {
        return getNomComplet();
    }
}
