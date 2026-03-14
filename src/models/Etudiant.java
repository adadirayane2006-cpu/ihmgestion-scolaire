package models;

import interfaces.Affichable;
import interfaces.Evaluable;
import interfaces.Personne;

import java.util.ArrayList;
import java.util.List;

/**
 * Représente un étudiant dans le système scolaire.
 * Implémente Personne, Evaluable et Affichable.
 */
public class Etudiant implements Personne, Evaluable, Affichable {
    private String id;
    private String nom;
    private String prenom;
    private String email;
    private String classe;
    private List<Note> notes;

    public Etudiant(String id, String nom, String prenom, String email, String classe) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.classe = classe;
        this.notes = new ArrayList<>();
    }

    // === Implémentation interface Personne ===
    @Override public String getId() { return id; }
    @Override public String getNom() { return nom; }
    @Override public String getPrenom() { return prenom; }
    @Override public String getNomComplet() { return prenom + " " + nom; }
    @Override public String getRole() { return "Étudiant"; }

    // === Implémentation interface Evaluable ===
    @Override
    public double calculerMoyenne() {
        if (notes.isEmpty()) return 0.0;
        double somme = 0;
        for (Note n : notes) {
            somme += n.getValeur();
        }
        return Math.round((somme / notes.size()) * 100.0) / 100.0;
    }

    @Override
    public String getAppreciation() {
        double moy = calculerMoyenne();
        if (moy >= 16) return "Très Bien";
        if (moy >= 14) return "Bien";
        if (moy >= 12) return "Assez Bien";
        if (moy >= 10) return "Passable";
        return "Insuffisant";
    }

    @Override
    public boolean estAdmis() {
        return calculerMoyenne() >= 10.0;
    }

    // === Implémentation interface Affichable ===
    @Override
    public String[] getEnteteTableau() {
        return new String[]{"ID", "Nom", "Prénom", "Classe", "Moyenne", "Mention", "Statut"};
    }

    @Override
    public Object[] getLignTableau() {
        return new Object[]{
            id, nom, prenom, classe,
            String.format("%.2f", calculerMoyenne()),
            getAppreciation(),
            estAdmis() ? "✅ Admis" : "❌ Refusé"
        };
    }

    @Override
    public String toResume() {
        return getNomComplet() + " | " + classe + " | Moy: " + calculerMoyenne();
    }

    // === Gestion des notes ===
    public void ajouterNote(Note note) { notes.add(note); }

    public void supprimerNote(String matiereId) {
        notes.removeIf(n -> n.getMatiereId().equals(matiereId));
    }

    public List<Note> getNotes() { return notes; }

    public Note getNoteParMatiere(String matiereId) {
        for (Note n : notes) {
            if (n.getMatiereId().equals(matiereId)) return n;
        }
        return null;
    }

    // Getters / Setters
    public void setNom(String nom) { this.nom = nom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getClasse() { return classe; }
    public void setClasse(String classe) { this.classe = classe; }

    @Override
    public String toString() { return getNomComplet() + " (" + classe + ")"; }
}
