package com.ecole.interfaces;

import java.util.List;

/**
 * Interface générique pour la gestion CRUD des entités
 */
public interface IGerable<T> {
    void ajouter(T element);
    void modifier(T element);
    void supprimer(String id);
    T trouverParId(String id);
    List<T> getTous();
    List<T> rechercher(String critere);
}
