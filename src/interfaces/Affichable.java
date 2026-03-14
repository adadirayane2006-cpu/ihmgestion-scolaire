package interfaces;

/**
 * Interface pour tout objet pouvant s'afficher sous forme de tableau.
 * Permet une uniformité dans l'affichage des données dans l'IHM.
 */
public interface Affichable {
    String[] getEnteteTableau();
    Object[] getLignTableau();
    String toResume();
}
