package interfaces;

/**
 * Interface pour tout objet pouvant être évalué (avoir des notes).
 * Implémentée par Etudiant.
 */
public interface Evaluable {
    double calculerMoyenne();
    String getAppreciation();
    boolean estAdmis();
}
