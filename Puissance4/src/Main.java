import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Partie partie = new Partie(7, 6, 4); // Grille standard 7x6 avec 4 pions à aligner

        System.out.println("\n" + "Bienvenue dans le jeu Puissance 4 !" + "\n");

        while (!partie.partieFinie()) {
            System.out.println(partie.afficher());
            System.out.println("Joueur " + (partie.getJoueur() == 1 ? "1 (X)" : "2 (O)") +
                    ", entrez le numéro de la colonne dans laquelle vous voulez jouer : ");

            int colonne = -1;
            boolean entreeValide = false;
            while (!entreeValide) {
                if (scanner.hasNextInt()) {
                    colonne = scanner.nextInt();
                    if (colonne >= 0 && colonne < 7 && partie.coupPossible(colonne)) {
                        entreeValide = true;
                    } else {
                        System.out.println("Colonne invalide ou pleine. Réessayez : ");
                    }
                } else {
                    System.out.println("Entrée invalide. Veuillez entrer un nombre valide.");
                    scanner.next(); // Nettoie l'entrée invalide
                }
            }

            partie.jouer(colonne);
        }

        if (partie.gagne()) {
            //System.out.println(partie.afficher());
            System.out.println("Un joueur a gagné !");
            System.out.println("Félicitations Joueur " + (partie.getJoueur() == 1 ? "2 (O)" : "1 (X)") + " ! Vous avez gagné !");
        } else {
            System.out.println("Match nul !");
        }

        scanner.close();
    }
}
