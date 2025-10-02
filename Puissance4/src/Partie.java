public class Partie {
    private int largeur;
    private int hauteur;
    private int nbPionsAAligner;
    private Grille g;
    private int joueur;

    public Partie(int largeur, int hauteur, int nbPionsAAligner) {
        this.largeur = largeur;
        this.hauteur = hauteur;
        this.nbPionsAAligner = nbPionsAAligner;
        this.g = new Grille(largeur, hauteur);
        this.joueur = 1; // 1 pour X, 2 pour O
    }

    public String afficher() {
        return g.afficher();
    }



    public boolean ligneDroite(int i, int j) {
        // Vérifie si il y a assez de place à droite
        if (j > largeur - nbPionsAAligner) return false;

        Case ref = g.getCase(i, j);  // Récupère la case à la position (i, j)
        if (ref instanceof CaseVide) return false;

        // Vérifie les cases à droite
        for (int k = 1; k < nbPionsAAligner; k++) {
            Case nextCase = g.getCase(i,j + k);
            if (nextCase == null || nextCase.getClass() != ref.getClass()) {
                return false;
            }
        }
        return true;
    }


    public boolean ligneBas(int i, int j) {
        // Vérifie si il y a assez de place vers le bas
        if (i > hauteur - nbPionsAAligner) return false;

        Case ref = g.getCase(i, j);  // Récupère la case à la position (i, j)
        if (ref instanceof CaseVide) return false;

        // Vérifie les cases vers le bas
        for (int k = 1; k < nbPionsAAligner; k++) {
            Case nextCase = g.getCase(i + k, j); // Utilisation de Coordonnees pour accéder aux cases
            if (nextCase == null || nextCase.getClass() != ref.getClass()) {
                return false;
            }
        }
        return true;
    }


    public boolean ligneBasDroite(int i, int j) {
        // Vérifie si il y a assez de place vers le bas et la droite
        if (i > hauteur - nbPionsAAligner || j > largeur - nbPionsAAligner) return false;

        Case ref = g.getCase(i, j);  // Récupère la case à la position (i, j)
        if (ref instanceof CaseVide) return false;

        // Vérifie les cases en diagonale vers le bas-droite
        for (int k = 1; k < nbPionsAAligner; k++) {
            Case nextCase = g.getCase(i + k, j + k); // Utilisation de Coordonnees pour accéder aux cases
            if (nextCase == null || nextCase.getClass() != ref.getClass()) {
                return false;
            }
        }
        return true;
    }


    public boolean ligneBasGauche(int i, int j) {
        // Vérifie si il y a assez de place vers le bas et la gauche
        if (i > hauteur - nbPionsAAligner || j < nbPionsAAligner - 1) return false;

        Case ref = g.getCase(i, j);  // Récupère la case à la position (i, j)
        if (ref instanceof CaseVide) return false;

        // Vérifie les cases en diagonale vers le bas-gauche
        for (int k = 1; k < nbPionsAAligner; k++) {
            Case nextCase = g.getCase(i + k, j - k); // Utilisation de Coordonnees pour accéder aux cases
            if (nextCase == null || nextCase.getClass() != ref.getClass()) {
                return false;
            }
        }
        return true;
    }



    public boolean gagne() {
        for (int i = 0; i < hauteur; i++) {
            for (int j = 0; j < largeur; j++) {
                Case jeton = g.getCase(i, j); // Récupère la case actuelle

                if (jeton != null && !(jeton instanceof CaseVide)) { // Vérifie si la case n'est pas vide
                    // Vérifie les alignements dans les 4 directions possibles
                    if (ligneDroite(i, j) || ligneBas(i, j) || ligneBasDroite(i, j) || ligneBasGauche(i, j)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }




    public boolean partieFinie() {
        return g.pleine() || gagne();
    }

    public boolean coupPossible(int colonne) {
        // Vérifie si la colonne est hors des limites de la grille
        if (colonne < 0 || colonne >= largeur) {
            return false;
        }

        // Vérifie si la première case de la colonne est vide (si on peut encore y jouer)
        return g.getCase(0, colonne) == null || g.getCase(0, colonne) instanceof CaseVide;
    }
    public void jouer(int colonne) {
        // Vérifier si le coup est possible avant de jouer
        if (!coupPossible(colonne)) {
            System.out.println("Coup impossible, la colonne est pleine !");
            return;
        }

        // Trouver la première case vide en partant du bas de la colonne
        for (int i = hauteur - 1; i >= 0; i--) {
            if (g.getCase(i, colonne) == null || g.getCase(i, colonne) instanceof CaseVide) {
                // Place le pion du joueur actuel
                g.setCase(i, colonne, joueur == 1 ? new CaseRouge(new Coordonnees(i, colonne)) : new CaseJaune(new Coordonnees(i, colonne)));

                // Afficher l'état de la grille après le coup
                System.out.println(g.afficher());

                // Changer de joueur
                joueur = 3 - joueur; // Alterne entre 1 et 2
                return;
            }
        }
    }

    public int getJoueur() {
        return joueur;
    }
}
