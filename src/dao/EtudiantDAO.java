package dao;

import interfaces.Stockable;
import models.Etudiant;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Gestion CRUD des étudiants en mémoire.
 * Implémente l'interface Stockable<Etudiant>.
 */
public class EtudiantDAO implements Stockable<Etudiant> {
    private Map<String, Etudiant> etudiants = new LinkedHashMap<>();
    private int compteur = 1;

    public EtudiantDAO() {
        // Données de démonstration
        Etudiant e1 = new Etudiant("E001", "Benali", "Youssef", "youssef@email.com", "L2 Info");
        Etudiant e2 = new Etudiant("E002", "Alami", "Fatima", "fatima@email.com", "L2 Info");
        Etudiant e3 = new Etudiant("E003", "Cherkaoui", "Omar", "omar@email.com", "L3 Info");
        Etudiant e4 = new Etudiant("E004", "Tazi", "Nadia", "nadia@email.com", "L3 Info");
        etudiants.put(e1.getId(), e1);
        etudiants.put(e2.getId(), e2);
        etudiants.put(e3.getId(), e3);
        etudiants.put(e4.getId(), e4);
        compteur = 5;
    }

    @Override
    public void ajouter(Etudiant e) {
        if (e.getId() == null || e.getId().isEmpty()) {
            // Auto-génération d'ID si vide
        }
        etudiants.put(e.getId(), e);
    }

    @Override
    public void modifier(Etudiant e) {
        etudiants.put(e.getId(), e);
    }

    @Override
    public void supprimer(String id) {
        etudiants.remove(id);
    }

    @Override
    public Etudiant rechercher(String id) {
        return etudiants.get(id);
    }

    @Override
    public List<Etudiant> getTous() {
        return new ArrayList<>(etudiants.values());
    }

    public String genererNouvelId() {
        return "E" + String.format("%03d", compteur++);
    }

    public List<Etudiant> getParClasse(String classe) {
        List<Etudiant> result = new ArrayList<>();
        for (Etudiant e : etudiants.values()) {
            if (e.getClasse().equalsIgnoreCase(classe)) result.add(e);
        }
        return result;
    }
}
