package com.ecole.utils;

import com.ecole.interfaces.IGerable;
import com.ecole.models.*;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Gestionnaire de données en mémoire — implémente IGerable pour chaque entité
 */
public class DataStore {

    private static DataStore instance;

    private final List<Etudiant>   etudiants  = new ArrayList<>();
    private final List<Professeur> professeurs= new ArrayList<>();
    private final List<Matiere>    matieres   = new ArrayList<>();

    private DataStore() { chargerDonneesDemoistration(); }

    public static DataStore getInstance() {
        if (instance == null) instance = new DataStore();
        return instance;
    }

    // ══════════════════════════════════════
    //  ETUDIANTS
    // ══════════════════════════════════════

    public List<Etudiant> getEtudiants() { return etudiants; }

    public void ajouterEtudiant(Etudiant e) { etudiants.add(e); }

    public void supprimerEtudiant(String id) {
        etudiants.removeIf(e -> e.getId().equals(id));
    }

    public Etudiant trouverEtudiant(String id) {
        return etudiants.stream().filter(e -> e.getId().equals(id)).findFirst().orElse(null);
    }

    public List<Etudiant> rechercherEtudiants(String critere) {
        String c = critere.toLowerCase();
        return etudiants.stream()
            .filter(e -> e.getNomComplet().toLowerCase().contains(c)
                      || e.getClasse().toLowerCase().contains(c)
                      || e.getMatricule().toLowerCase().contains(c))
            .collect(Collectors.toList());
    }

    public List<Etudiant> getEtudiantsParClasse(String classe) {
        return etudiants.stream()
            .filter(e -> e.getClasse().equalsIgnoreCase(classe))
            .collect(Collectors.toList());
    }

    // ══════════════════════════════════════
    //  PROFESSEURS
    // ══════════════════════════════════════

    public List<Professeur> getProfesseurs() { return professeurs; }

    public void ajouterProfesseur(Professeur p) { professeurs.add(p); }

    public void supprimerProfesseur(String id) {
        professeurs.removeIf(p -> p.getId().equals(id));
    }

    public Professeur trouverProfesseur(String id) {
        return professeurs.stream().filter(p -> p.getId().equals(id)).findFirst().orElse(null);
    }

    public List<Professeur> rechercherProfesseurs(String critere) {
        String c = critere.toLowerCase();
        return professeurs.stream()
            .filter(p -> p.getNomComplet().toLowerCase().contains(c)
                      || p.getSpecialite().toLowerCase().contains(c))
            .collect(Collectors.toList());
    }

    // ══════════════════════════════════════
    //  MATIERES
    // ══════════════════════════════════════

    public List<Matiere> getMatieres() { return matieres; }

    public void ajouterMatiere(Matiere m) { matieres.add(m); }

    public void supprimerMatiere(String id) {
        matieres.removeIf(m -> m.getId().equals(id));
    }

    public Matiere trouverMatiere(String id) {
        return matieres.stream().filter(m -> m.getId().equals(id)).findFirst().orElse(null);
    }

    // ══════════════════════════════════════
    //  STATISTIQUES
    // ══════════════════════════════════════

    public double getMoyenneGenerale() {
        return etudiants.stream()
            .mapToDouble(Etudiant::calculerMoyenne)
            .average().orElse(0.0);
    }

    public long getNombreAdmis() {
        return etudiants.stream().filter(Etudiant::estAdmis).count();
    }

    public long getNombreEchoues() {
        return etudiants.stream().filter(e -> !e.estAdmis()).count();
    }

    public List<String> getClasses() {
        return etudiants.stream()
            .map(Etudiant::getClasse)
            .distinct()
            .sorted()
            .collect(Collectors.toList());
    }

    // ══════════════════════════════════════
    //  DONNÉES DE DÉMONSTRATION
    // ══════════════════════════════════════

    private void chargerDonneesDemoistration() {
        // Professeurs
        Professeur p1 = new Professeur("Benali", "Ahmed", "a.benali@ecole.ma",
                "0661234567", "Mathématiques", "Professeur Principal");
        Professeur p2 = new Professeur("Tazi", "Fatima", "f.tazi@ecole.ma",
                "0662345678", "Informatique", "Maître de Conférences");
        Professeur p3 = new Professeur("Chraibi", "Youssef", "y.chraibi@ecole.ma",
                "0663456789", "Physique", "Professeur");
        professeurs.addAll(Arrays.asList(p1, p2, p3));

        // Matières
        Matiere m1 = new Matiere("Mathématiques", 3, p1.getId(), "1ère Année");
        Matiere m2 = new Matiere("Algorithmique",  3, p2.getId(), "1ère Année");
        Matiere m3 = new Matiere("Physique",       2, p3.getId(), "1ère Année");
        Matiere m4 = new Matiere("Analyse",        3, p1.getId(), "2ème Année");
        Matiere m5 = new Matiere("Programmation Java", 3, p2.getId(), "2ème Année");
        matieres.addAll(Arrays.asList(m1, m2, m3, m4, m5));

        // Étudiants 1ère Année
        String[][] data1 = {
            {"Alaoui",    "Karim",   "k.alaoui@etud.ma",    "0670001111"},
            {"Bennani",   "Sara",    "s.bennani@etud.ma",   "0670002222"},
            {"Idrissi",   "Omar",    "o.idrissi@etud.ma",   "0670003333"},
            {"Chakir",    "Nadia",   "n.chakir@etud.ma",    "0670004444"},
            {"Ouali",     "Hassan",  "h.ouali@etud.ma",     "0670005555"},
        };
        double[][] notes1 = {
            {15.5, 14.0, 12.5},
            {18.0, 17.5, 16.0},
            { 9.0,  8.5, 11.0},
            {13.0, 15.5, 14.0},
            {11.5, 10.0,  9.5},
        };

        for (int i = 0; i < data1.length; i++) {
            Etudiant e = new Etudiant(data1[i][0], data1[i][1], data1[i][2], data1[i][3],
                    "1ère Année", LocalDate.of(2003, (i % 12) + 1, 15));
            e.ajouterNote(new Note(m1.getId(), m1.getNom(), notes1[i][0], m1.getCoefficient(), e.getId(), "Examen"));
            e.ajouterNote(new Note(m2.getId(), m2.getNom(), notes1[i][1], m2.getCoefficient(), e.getId(), "Examen"));
            e.ajouterNote(new Note(m3.getId(), m3.getNom(), notes1[i][2], m3.getCoefficient(), e.getId(), "Examen"));
            etudiants.add(e);
        }

        // Étudiants 2ème Année
        String[][] data2 = {
            {"Mansouri", "Leila",    "l.mansouri@etud.ma",  "0671001111"},
            {"Ziani",    "Rachid",   "r.ziani@etud.ma",     "0671002222"},
            {"Filali",   "Amina",    "a.filali@etud.ma",    "0671003333"},
        };
        double[][] notes2 = {
            {14.0, 16.5},
            {12.5, 11.0},
            {17.0, 18.0},
        };

        for (int i = 0; i < data2.length; i++) {
            Etudiant e = new Etudiant(data2[i][0], data2[i][1], data2[i][2], data2[i][3],
                    "2ème Année", LocalDate.of(2002, (i % 12) + 1, 20));
            e.ajouterNote(new Note(m4.getId(), m4.getNom(), notes2[i][0], m4.getCoefficient(), e.getId(), "Examen"));
            e.ajouterNote(new Note(m5.getId(), m5.getNom(), notes2[i][1], m5.getCoefficient(), e.getId(), "Examen"));
            etudiants.add(e);
        }
    }
}
