package bibliotheque;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Bibliotheque b = new Bibliotheque();
        Scanner sc = new Scanner(System.in);

        b.chargerDepuisFichiers();

        int choix;

        do {
            System.out.println(" MENU BIBLIOTHEQUE ");
            System.out.println("1) Ajouter un livre");
            System.out.println("2) Afficher tous les livres");
            System.out.println("3) Rechercher un livre");
            System.out.println("4) Supprimer un livre");
            System.out.println("5) Ajouter un adherent");
            System.out.println("6) Afficher les adherents");
            System.out.println("7) Emprunter un livre");
            System.out.println("8) Retourner un livre");
            System.out.println("9) Historique emprunts");
            System.out.println("0) Quitter");
            System.out.print("Choix : ");

            while (!sc.hasNextInt()) {
                System.out.println("Erreur : entrez un nombre");
                sc.nextLine();
                System.out.print("Choix : ");
            }

            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {

                case 1 -> {
                    System.out.print("Titre : ");
                    String t = sc.nextLine();
                    System.out.print("Auteur : ");
                    String a = sc.nextLine();
                    System.out.print("ISBN : ");
                    String i = sc.nextLine();
                    System.out.print("Annee : ");
                    int an = sc.nextInt(); sc.nextLine();
                    b.ajouterLivre(new Livre(t, a, i, an));
                    System.out.println("Livre ajoute");
                }

                case 2 -> b.afficherLivres();

                case 3 -> {
                    System.out.println("1) Titre  2) Auteur  3) ISBN");
                    int r = sc.nextInt(); sc.nextLine();
                    if (r == 1) {
                        System.out.print("Titre : ");
                        List<Livre> res = b.chercherLivreParTitre(sc.nextLine());
                        res.forEach(System.out::println);
                    } else if (r == 2) {
                        System.out.print("Auteur : ");
                        List<Livre> res = b.chercherLivreParAuteur(sc.nextLine());
                        res.forEach(System.out::println);
                    } else {
                        System.out.print("ISBN : ");
                        Livre l = b.chercherLivreParIsbn(sc.nextLine());
                        System.out.println(l == null ? "Introuvable" : l);
                    }
                }

                case 4 -> {
                    System.out.print("ISBN : ");
                    System.out.println(
                            b.supprimerLivreParIsbn(sc.nextLine())
                                    ? "Supprime"
                                    : "Impossible"
                    );
                }

                case 5 -> {
                    System.out.print("ID : ");
                    int id = sc.nextInt(); sc.nextLine();
                    System.out.print("Nom : ");
                    String n = sc.nextLine();
                    System.out.print("Prenom : ");
                    String p = sc.nextLine();
                    b.ajouterAdherent(new Adherent(id, n, p));
                    System.out.println("Adherent ajoute.");
                }

                case 6 -> b.afficherAdherents();

                case 7 -> {
                    System.out.print("ID adherent : ");
                    int id = sc.nextInt(); sc.nextLine();
                    System.out.print("ISBN : ");
                    b.emprunterLivre(id, sc.nextLine());
                }

                case 8 -> {
                    System.out.print("ID adherent : ");
                    int id = sc.nextInt(); sc.nextLine();
                    System.out.print("ISBN : ");
                    b.retournerLivre(id, sc.nextLine());
                }

                case 9 -> {
                    System.out.print("ID adherent : ");
                    int id = sc.nextInt(); sc.nextLine();
                    b.afficherHistoriqueAdherent(id);
                }

                case 0 -> System.out.println("Au revoir ");
                default -> System.out.println("Choix invalide");
            }

        } while (choix != 0);

        sc.close();
    }
}
