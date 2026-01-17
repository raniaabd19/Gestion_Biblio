package bibliotheque;
import java.util.ArrayList;
import java.util.List;

public class Adherent {

    private int id;
    private String nom;
    private String prenom;
    private List<Emprunt> emprunts;

    public Adherent(int id, String nom, String prenom) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.emprunts = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public List<Emprunt> getEmprunts() {
        return emprunts;
    }

    public boolean peutEmprunter() {
        return emprunts.size() < 3;
    }

    public void ajouterEmprunt(Emprunt emprunt) {
        emprunts.add(emprunt);
    }

    public void retirerEmprunt(Emprunt emprunt) {
        emprunts.remove(emprunt);
    }

    @Override
    public String toString() {
        return "Adherent{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", empruntsEnCours=" + emprunts.size() +
                '}';
    }
}
