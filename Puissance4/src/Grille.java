import java.util.HashMap;
public class Grille {
    private int largeur;
    private int hauteur;
    private HashMap<Coordonnees, Case> cases;

    // Constructeur
    public Grille(int largeur, int hauteur) {
        this.largeur = largeur;
        this.hauteur = hauteur;
        this.cases = new HashMap<Coordonnees, Case>();
    }

    // Méthode pour définir une case
    public void setCase(int i, int j, Case caseActuelle) {
        if (i >= 0 && i < hauteur && j >= 0 && j < largeur) {
            Coordonnees coord = new Coordonnees(i, j);
            this.cases.put(coord, caseActuelle);
        } else {
            System.out.println("Coordonnées hors de la grille !");
        }
    }

    // Méthode pour obtenir une case
    public Case getCase(int i, int j) {
        Coordonnees coord = new Coordonnees(i, j);
        return this.cases.get(coord);
    }

    // Méthode pour afficher la grille
    public String afficher() {
        StringBuilder sb = new StringBuilder();

        // Ajouter les numéros de colonnes
        sb.append("    ");
        for (int j = 0; j < largeur-1; j++) {
            sb.append(String.format("%02d-", j));
        }
        sb.append(String.format("%02d", largeur-1));
        sb.append("\n");

        // Ajouter la ligne supérieure
        sb.append("----");
        for (int j = 0; j < largeur; j++) {
            sb.append("---");
        }
        sb.append("\n");

        // Ajouter chaque ligne de la grille
        for (int i = 0; i < hauteur; i++) {
            sb.append(String.format("%02d|", i)); // Numéro de ligne
            for (int j = 0; j < largeur; j++) {
                Case caseActuelle = getCase(i, j);
                if (caseActuelle != null) {
                    sb.append(" ");
                    sb.append(caseActuelle.afficher());
                    sb.append(" ");
                } else {
                    sb.append(" _ ");  // Afficher un indicateur pour une case non définie
                }
            }
            sb.append("|\n");
        }

        // Ajouter la ligne inférieure
        sb.append("----");
        for (int j = 0; j < largeur; j++) {
            sb.append("---");
        }
        sb.append("\n");

        return sb.toString();
    }





    // Méthode pour vérifier si la grille est pleine
    public boolean pleine() {
        return cases.size() == largeur * hauteur;
    }
}
