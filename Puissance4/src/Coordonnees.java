public class Coordonnees {
    private int i;
    private int j;

    // Constructeur
    public Coordonnees(int i, int j) {
        this.i = i;
        this.j = j;
    }

    public int getI() {
        return i;
    }

    public void setI(int i) {
        this.i = i;
    }

    public int getJ() {
        return j;
    }

    public void setJ(int j) {
        this.j = j;
    }

    // Redéfinition de la méthode equals
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;  // Si les deux objets sont identiques, retourne true
        }
        if (o == null || getClass() != o.getClass()) {
            return false;  // Si l'objet est null ou si les classes sont différentes, retourne false
        }
        Coordonnees that = (Coordonnees) o;
        return i == that.i && j == that.j;  // Compare les valeurs des attributs i et j
    }

    // Redéfinition de la méthode hashCode
    @Override
    public int hashCode() {
        return Integer.hashCode(i) + Integer.hashCode(j);  // Utilise i et j pour générer le hashCode, en suivant une structure similaire
    }


}