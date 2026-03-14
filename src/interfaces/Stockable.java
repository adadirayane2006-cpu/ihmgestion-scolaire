package interfaces;

import java.util.List;

/**
 * Interface générique pour la gestion CRUD des entités.
 * Implémentée par tous les DAO (Data Access Objects).
 */
public interface Stockable<T> {
    void ajouter(T element);
    void modifier(T element);
    void supprimer(String id);
    T rechercher(String id);
    List<T> getTous();
}
