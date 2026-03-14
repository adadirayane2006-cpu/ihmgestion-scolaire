package dao;

import interfaces.Stockable;
import models.Professeur;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Gestion CRUD des professeurs en mémoire.
 * Implémente l'interface Stockable<Professeur>.
 */
public class ProfesseurDAO implements Stockable<Professeur> {
    private Map<String, Professeur> professeurs = new LinkedHashMap<>();
    private int compteur = 1;

    public ProfesseurDAO() {
        // Données de démonstration
        Professeur p1 = new Professeur("P001", "Idrissi", "Hassan", "Informatique", "h.idrissi@ecole.ma");
        Professeur p2 = new Professeur("P002", "Moussaoui", "Leila", "Mathématiques", "l.moussaoui@ecole.ma");
        Professeur p3 = new Professeur("P003", "Berrada", "Karim", "Réseaux", "k.berrada@ecole.ma");
        professeurs.put(p1.getId(), p1);
        professeurs.put(p2.getId(), p2);
        professeurs.put(p3.getId(), p3);
        compteur = 4;
    }

    @Override
    public void ajouter(Professeur p) { professeurs.put(p.getId(), p); }

    @Override
    public void modifier(Professeur p) { professeurs.put(p.getId(), p); }

    @Override
    public void supprimer(String id) { professeurs.remove(id); }

    @Override
    public Professeur rechercher(String id) { return professeurs.get(id); }

    @Override
    public List<Professeur> getTous() { return new ArrayList<>(professeurs.values()); }

    public String genererNouvelId() {
        return "P" + String.format("%03d", compteur++);
    }
}
