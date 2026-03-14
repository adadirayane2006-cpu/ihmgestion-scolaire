package com.ecole.interfaces;

/**
 * Interface pour tout élément pouvant être évalué (noté)
 */
public interface IEvaluable {
    double calculerMoyenne();
    String getResultat();
    boolean estAdmis();
    String getMention();
}
