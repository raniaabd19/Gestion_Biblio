package bibliotheque;
import java.util.ArrayList;
import java.util.List;
import java.io.*;

public class Bibliotheque {

    private List<Livre> livres;
    private List<Adherent> adherents;
    private List<Emprunt> emprunts;

    private static final String FICHIER_LIVRES = "data/livres.csv";
    private static final String FICHIER_ADHERENTS = "data/adherents.csv";

    public Bibliotheque() {
        livres = new ArrayList<>();
        adherents = new ArrayList<>();
        emprunts = new ArrayList<>();
    }

    public void chargerDepuisFichiers() {
        chargerLivres();
        chargerAdherents();
    }

    private void chargerLivres() {
        File f = new File(FICHIER_LIVRES);
        if (!f.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] p = line.split(";");
                Livre l = new Livre(p[0], p[1], p[2], Integer.parseInt(p[3]));
                l.setDisponible(Boolean.parseBoolean(p[4]));
                livres.add(l);
            }
        } catch (Exception e) {
            System.out.println("Erreur chargement livres");
        }
    }

    private void chargerAdherents() {
        File f = new File(FICHIER_ADHERENTS);
        if (!f.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] p = line.split(";");
                adherents.add(new Adherent(
                        Integer.parseInt(p[0]), p[1], p[2]
                ));
            }
        } catch (Exception e) {
            System.out.println("Erreur chargement adherents");
        }
    }

    private void sauvegarderLivres() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FICHIER_LIVRES))) {
            for (Livre l : livres) {
                pw.println(
                        l.getTitre() + ";" +
                                l.getAuteur() + ";" +
                                l.getIsbn() + ";" +
                                l.getAnnee() + ";" +
                                l.isDisponible()
                );
            }
        } catch (Exception e) {
            System.out.println("Erreur sauvegarde livres");
        }
    }

    private void sauvegarderAdherents() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FICHIER_ADHERENTS))) {
            for (Adherent a : adherents) {
                pw.println(a.getId() + ";" + a.getNom() + ";" + a.getPrenom());
            }
        } catch (Exception e) {
            System.out.println("Erreur sauvegarde adherents");
        }
    }

    public void ajouterLivre(Livre livre) {
        livres.add(livre);
        sauvegarderLivres();
    }

    public void afficherLivres() {
        if (livres.isEmpty()) System.out.println("Aucun livre");
        else livres.forEach(System.out::println);
    }

    public Livre chercherLivreParIsbn(String isbn) {
        for (Livre l : livres)
            if (l.getIsbn().equalsIgnoreCase(isbn)) return l;
        return null;
    }

    public List<Livre> chercherLivreParTitre(String titre) {
        List<Livre> res = new ArrayList<>();
        for (Livre l : livres)
            if (l.getTitre().toLowerCase().contains(titre.toLowerCase()))
                res.add(l);
        return res;
    }

    public List<Livre> chercherLivreParAuteur(String auteur) {
        List<Livre> res = new ArrayList<>();
        for (Livre l : livres)
            if (l.getAuteur().toLowerCase().contains(auteur.toLowerCase()))
                res.add(l);
        return res;
    }

    public boolean supprimerLivreParIsbn(String isbn) {
        Livre l = chercherLivreParIsbn(isbn);
        if (l == null || !l.isDisponible()) return false;

        boolean ok = livres.remove(l);
        if (ok) sauvegarderLivres();
        return ok;
    }

    public void ajouterAdherent(Adherent a) {
        adherents.add(a);
        sauvegarderAdherents();
    }

    public void afficherAdherents() {
        if (adherents.isEmpty()) System.out.println("Aucun adherent");
        else adherents.forEach(System.out::println);
    }

    public Adherent chercherAdherentParId(int id) {
        for (Adherent a : adherents)
            if (a.getId() == id) return a;
        return null;
    }


    public boolean emprunterLivre(int idAdherent, String isbn) {
        Adherent a = chercherAdherentParId(idAdherent);
        Livre l = chercherLivreParIsbn(isbn);

        if (a == null || l == null || !l.isDisponible() || !a.peutEmprunter())
            return false;

        l.setDisponible(false);
        Emprunt e = new Emprunt(l, a);
        emprunts.add(e);
        a.ajouterEmprunt(e);

        sauvegarderLivres();
        return true;
    }

    public boolean retournerLivre(int idAdherent, String isbn) {
        for (Emprunt e : emprunts) {
            if (e.getAdherent().getId() == idAdherent &&
                    e.getLivre().getIsbn().equalsIgnoreCase(isbn) &&
                    !e.estRendu()) {

                e.rendre();
                e.getAdherent().retirerEmprunt(e);
                sauvegarderLivres();
                return true;
            }
        }
        return false;
    }

    public void afficherHistoriqueAdherent(int id) {
        boolean trouve = false;
        for (Emprunt e : emprunts)
            if (e.getAdherent().getId() == id) {
                System.out.println(e);
                trouve = true;
            }
        if (!trouve) System.out.println("Aucun emprunt");
    }
}
