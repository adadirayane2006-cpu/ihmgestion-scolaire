package com.ecole.interfaces;

/**
 * Interface pour l'export de données
 */
public interface IExportable {
    String exporterCSV();
    String exporterTXT();
    void afficherBulletin();
}
