public abstract class Case {
    private Coordonnees p;

    // Constructeur
    public Case(Coordonnees p) {
        this.p = p;
    }

    public int getI() {
        return p.getI();
    }

    public int getJ() {
        return p.getJ();
    }

    // methode abstraite afficher
    public abstract String afficher();
}
