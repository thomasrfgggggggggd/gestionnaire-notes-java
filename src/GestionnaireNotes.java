import java.util.ArrayList;

/**
 * Contient la liste des notes et fait les calculs dessus.
 */
public class GestionnaireNotes {

    private ArrayList<Note> notes;

    public GestionnaireNotes() {
        notes = new ArrayList<>();
    }

    public void ajouter(Note note) {
        notes.add(note);
    }

    public int getNombreNotes() {
        return notes.size();
    }

    public void afficher() {
        for (int i = 0; i < notes.size(); i++) {
            System.out.println((i + 1) + ". " + notes.get(i));
        }
    }

    /**
     * Moyenne pondérée : somme(note x coef) / somme(coef).
     * Renvoie 0 s'il n'y a aucune note, pour ne pas diviser par 0.
     */
    public double calculerMoyenne() {
        double somme = 0;
        double sommeCoef = 0;
        for (Note n : notes) {
            somme = somme + n.getValeur() * n.getCoefficient();
            sommeCoef = sommeCoef + n.getCoefficient();
        }
        if (sommeCoef == 0) {
            return 0;
        }
        return somme / sommeCoef;
    }
}
