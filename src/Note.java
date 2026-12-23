import java.util.Locale;

/**
 * Une note obtenue dans une matière, avec son coefficient.
 */
public class Note {

    private String matiere;
    private double valeur;
    private double coefficient;

    public Note(String matiere, double valeur, double coefficient) {
        this.matiere = matiere;
        this.valeur = valeur;
        this.coefficient = coefficient;
    }

    public String getMatiere() {
        return matiere;
    }

    public double getValeur() {
        return valeur;
    }

    public double getCoefficient() {
        return coefficient;
    }

    @Override
    public String toString() {
        return String.format(Locale.FRANCE, "%s : %.2f/20 (coef %.1f)",
                matiere, valeur, coefficient);
    }
}
