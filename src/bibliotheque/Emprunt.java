package bibliotheque;
import java.time.LocalDate;

public class Emprunt {

    private Livre livre;
    private Adherent adherent;
    private LocalDate dateEmprunt;
    private LocalDate dateRetour;

    public Emprunt(Livre livre, Adherent adherent) {
        this.livre = livre;
        this.adherent = adherent;
        this.dateEmprunt = LocalDate.now();
        this.dateRetour = null;
    }

    public Livre getLivre() {
        return livre;
    }

    public Adherent getAdherent() {
        return adherent;
    }

    public LocalDate getDateEmprunt() {
        return dateEmprunt;
    }

    public LocalDate getDateRetour() {
        return dateRetour;
    }

    public boolean estRendu() {
        return dateRetour != null;
    }

    public void rendre() {
        this.dateRetour = LocalDate.now();
        livre.setDisponible(true);
    }

    @Override
    public String toString() {
        return "Emprunt{" +
                "livre=" + livre.getTitre() +
                ", adherent=" + adherent.getNom() +
                ", dateEmprunt=" + dateEmprunt +
                ", dateRetour=" + dateRetour +
                '}';
    }
}
