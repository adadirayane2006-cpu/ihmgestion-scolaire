package models;

/**
 * Représente une note attribuée à un étudiant pour une matière.
 */
public class Note {
    private String etudiantId;
    private String matiereId;
    private double valeur;
    private String commentaire;

    public Note(String etudiantId, String matiereId, double valeur, String commentaire) {
        this.etudiantId = etudiantId;
        this.matiereId = matiereId;
        this.valeur = valeur;
        this.commentaire = commentaire;
    }

    public String getEtudiantId() { return etudiantId; }
    public String getMatiereId() { return matiereId; }
    public double getValeur() { return valeur; }
    public void setValeur(double valeur) { this.valeur = valeur; }
    public String getCommentaire() { return commentaire; }
    public void setCommentaire(String commentaire) { this.commentaire = commentaire; }
}
