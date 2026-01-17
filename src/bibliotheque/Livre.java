package bibliotheque;

public class Livre {
    private String titre;
    private String auteur;
    private String isbn;
    private int annee;
    private boolean disponible;

    public Livre(String titre, String auteur, String isbn, int annee) {
        this.titre = titre;
        this.auteur = auteur;
        this.isbn = isbn;
        this.annee = annee;
        this.disponible = true;
    }

    public String getTitre() {
        return titre;
    }

    public String getAuteur() {
        return auteur;
    }

    public String getIsbn() {
        return isbn;
    }

    public int getAnnee() {
        return annee;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    @Override
    public String toString() {
        return "Livre [" +
                "titre='" + titre + '\'' +
                ", auteur='" + auteur + '\'' +
                ", isbn='" + isbn + '\'' +
                ", annee=" + annee +
                ", disponible=" + disponible +
                ']';
    }
}
