public class CaseJaune extends Case {

    // Constructeur
    public CaseJaune(Coordonnees p) {
        super(p);
    }

    // Redéfinition de la méthode afficher
    @Override
    public String afficher() {
        return "O";
    }
}
