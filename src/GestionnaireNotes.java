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

    /**
     * Supprime une note à partir de son numéro affiché (1, 2, 3...).
     * Renvoie false si le numéro n'existe pas.
     */
    public boolean supprimer(int numero) {
        if (numero < 1 || numero > notes.size()) {
            return false;
        }
        notes.remove(numero - 1);
        return true;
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

    /** Moyenne pondérée d'une seule matière. */
    public double calculerMoyenneMatiere(String matiere) {
        GestionnaireNotes notesMatiere = new GestionnaireNotes();
        for (Note n : notes) {
            if (n.getMatiere().equalsIgnoreCase(matiere)) {
                notesMatiere.ajouter(n);
            }
        }
        return notesMatiere.calculerMoyenne();
    }

    /** Liste des matières, chacune une seule fois. */
    public ArrayList<String> getMatieres() {
        ArrayList<String> matieres = new ArrayList<>();
        for (Note n : notes) {
            boolean dejaVue = false;
            for (String m : matieres) {
                if (m.equalsIgnoreCase(n.getMatiere())) {
                    dejaVue = true;
                }
            }
            if (!dejaVue) {
                matieres.add(n.getMatiere());
            }
        }
        return matieres;
    }
}
