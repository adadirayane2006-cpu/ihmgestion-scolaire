package com.ecole.interfaces;

/**
 * Interface de base pour toute personne dans le système scolaire
 */
public interface IPersonne {
    String getId();
    String getNom();
    String getPrenom();
    String getEmail();
    String getNomComplet();
    void afficherInfo();
}
