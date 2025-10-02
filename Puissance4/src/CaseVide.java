

// Sous-classe CaseVide
public class CaseVide extends Case {

    // Constructeur
    public CaseVide(Coordonnees p) {
        super(p);
    }

    // Redéfinition de la méthode afficher
    @Override
    public String afficher() {
        return " ";
    }
}
