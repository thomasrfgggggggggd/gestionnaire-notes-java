/**
 * Vérifie les calculs avec des résultats connus à l'avance.
 */
public class TestGestionnaire {

    private static int erreurs = 0;

    public static void verifier(String nom, boolean condition) {
        if (condition) {
            System.out.println("OK      " + nom);
        } else {
            System.out.println("ERREUR  " + nom);
            erreurs++;
        }
    }

    /** Deux double calculés ne sont presque jamais égaux pile, on tolère un petit écart. */
    public static boolean presqueEgal(double a, double b) {
        return Math.abs(a - b) < 0.0001;
    }

    public static void main(String[] args) {
        GestionnaireNotes g = new GestionnaireNotes();
        verifier("moyenne sans note = 0", g.calculerMoyenne() == 0);

        g.ajouter(new Note("Maths", 12, 3));
        g.ajouter(new Note("Java", 15, 2));
        g.ajouter(new Note("maths", 8, 1));

        verifier("3 notes enregistrées", g.getNombreNotes() == 3);
        // (12x3 + 15x2 + 8x1) / 6 = 74 / 6
        verifier("moyenne générale pondérée", presqueEgal(g.calculerMoyenne(), 74.0 / 6));
        // (12x3 + 8x1) / 4 = 11
        verifier("Maths et maths = même matière", presqueEgal(g.calculerMoyenneMatiere("Maths"), 11));
        verifier("2 matières différentes", g.getMatieres().size() == 2);

        verifier("supprimer le numéro 0 est refusé", !g.supprimer(0));
        verifier("supprimer le numéro 4 est refusé", !g.supprimer(4));
        verifier("supprimer le numéro 3 marche", g.supprimer(3));
        verifier("moyenne juste après suppression", presqueEgal(g.calculerMoyenne(), 66.0 / 5));

        System.out.println(erreurs + " erreur(s)");
    }
}
