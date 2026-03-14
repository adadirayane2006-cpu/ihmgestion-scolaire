package com.ecole.models;

import com.ecole.interfaces.IEvaluable;
import com.ecole.interfaces.IExportable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe Etudiant - implémente IPersonne (via Personne), IEvaluable, IExportable
 */
public class Etudiant extends Personne implements IEvaluable, IExportable {

    private String classe;
    private LocalDate dateNaissance;
    private List<Note> notes;
    private String matricule;

    public Etudiant(String nom, String prenom, String email, String telephone,
                    String classe, LocalDate dateNaissance) {
        super(nom, prenom, email, telephone);
        this.classe = classe;
        this.dateNaissance = dateNaissance;
        this.notes = new ArrayList<>();
        this.matricule = "ETU-" + id;
    }

    public Etudiant(String id, String nom, String prenom, String email, String telephone,
                    String classe, LocalDate dateNaissance) {
        super(id, nom, prenom, email, telephone);
        this.classe = classe;
        this.dateNaissance = dateNaissance;
        this.notes = new ArrayList<>();
        this.matricule = "ETU-" + id;
    }

    /** Ajouter une note à l'étudiant */
    public void ajouterNote(Note note) {
        notes.add(note);
    }

    /** Supprimer une note par matière */
    public void supprimerNote(String matiereId) {
        notes.removeIf(n -> n.getMatiereId().equals(matiereId));
    }

    // ───── IEvaluable ─────

    @Override
    public double calculerMoyenne() {
        if (notes.isEmpty()) return 0.0;
        double totalPoints = 0;
        double totalCoeff  = 0;
        for (Note n : notes) {
            totalPoints += n.getValeur() * n.getCoefficient();
            totalCoeff  += n.getCoefficient();
        }
        return totalCoeff == 0 ? 0 : Math.round((totalPoints / totalCoeff) * 100.0) / 100.0;
    }

    @Override
    public String getResultat() {
        double moy = calculerMoyenne();
        return moy >= 10 ? "ADMIS" : "REDOUBLANT";
    }

    @Override
    public boolean estAdmis() {
        return calculerMoyenne() >= 10;
    }

    @Override
    public String getMention() {
        double moy = calculerMoyenne();
        if (moy >= 16)      return "Très Bien";
        else if (moy >= 14) return "Bien";
        else if (moy >= 12) return "Assez Bien";
        else if (moy >= 10) return "Passable";
        else                return "Insuffisant";
    }

    // ───── IExportable ─────

    @Override
    public String exporterCSV() {
        StringBuilder sb = new StringBuilder();
        sb.append("Matricule,Nom,Prénom,Classe,Matière,Note,Coefficient\n");
        for (Note n : notes) {
            sb.append(matricule).append(",")
              .append(nom).append(",")
              .append(prenom).append(",")
              .append(classe).append(",")
              .append(n.getMatiere()).append(",")
              .append(n.getValeur()).append(",")
              .append(n.getCoefficient()).append("\n");
        }
        return sb.toString();
    }

    @Override
    public String exporterTXT() {
        return afficherBulletinString();
    }

    @Override
    public void afficherBulletin() {
        System.out.println(afficherBulletinString());
    }

    public String afficherBulletinString() {
        StringBuilder sb = new StringBuilder();
        sb.append("╔══════════════════════════════════════╗\n");
        sb.append("║        BULLETIN DE NOTES              ║\n");
        sb.append("╠══════════════════════════════════════╣\n");
        sb.append("║ Étudiant : ").append(getNomComplet()).append("\n");
        sb.append("║ Matricule: ").append(matricule).append("\n");
        sb.append("║ Classe   : ").append(classe).append("\n");
        sb.append("╠══════════════════════════════════════╣\n");
        for (Note n : notes) {
            sb.append("║ ").append(n.getMatiere())
              .append(" : ").append(n.getValeur())
              .append("/20 (coeff ").append(n.getCoefficient()).append(")\n");
        }
        sb.append("╠══════════════════════════════════════╣\n");
        sb.append("║ Moyenne  : ").append(calculerMoyenne()).append("/20\n");
        sb.append("║ Mention  : ").append(getMention()).append("\n");
        sb.append("║ Résultat : ").append(getResultat()).append("\n");
        sb.append("╚══════════════════════════════════════╝\n");
        return sb.toString();
    }

    // ───── Getters / Setters ─────
    public String getClasse()          { return classe; }
    public void setClasse(String c)    { this.classe = c; }
    public LocalDate getDateNaissance(){ return dateNaissance; }
    public List<Note> getNotes()       { return notes; }
    public String getMatricule()       { return matricule; }
}
