package interfaces;

/**
 * Interface représentant une personne dans le système scolaire.
 * Toute personne doit avoir un identifiant, un nom et un prénom.
 */
public interface Personne {
    String getId();
    String getNom();
    String getPrenom();
    String getNomComplet();
    String getRole(); // "Étudiant" ou "Professeur"
}
