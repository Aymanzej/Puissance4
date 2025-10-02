public class CaseRouge extends Case {

    // Constructeur
    public CaseRouge(Coordonnees p) {
        super(p);
    }

    // Redéfinition de la méthode afficher
    @Override
    public String afficher() {
        return "X";
    }
}