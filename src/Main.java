import java.util.Locale;
import java.util.Scanner;

/**
 * Menu du programme.
 */
public class Main {

    public static void afficherMenu() {
        System.out.println();
        System.out.println("=== Gestionnaire de notes ===");
        System.out.println("1 : Ajouter une note");
        System.out.println("2 : Afficher les notes");
        System.out.println("3 : Moyenne générale");
        System.out.println("4 : Moyenne par matière");
        System.out.println("5 : Supprimer une note");
        System.out.println("0 : Quitter");
    }

    /** Redemande un entier tant que la saisie n'en est pas un. */
    public static int lireEntier(Scanner sc, String message) {
        System.out.print(message);
        while (!sc.hasNextInt()) {
            sc.nextLine();
            System.out.println("Il faut un nombre entier.");
            System.out.print(message);
        }
        int nombre = sc.nextInt();
        sc.nextLine(); // vide la fin de la ligne
        return nombre;
    }

    /** Redemande un nombre tant qu'il n'est pas compris entre min et max. */
    public static double lireNombre(Scanner sc, String message, double min, double max) {
        double nombre = 0;
        boolean correct = false;
        while (!correct) {
            System.out.print(message);
            if (sc.hasNextDouble()) {
                nombre = sc.nextDouble();
                correct = nombre >= min && nombre <= max;
            }
            sc.nextLine();
            if (!correct) {
                System.out.printf(Locale.FRANCE,
                        "Il faut un nombre entre %.1f et %.1f (avec une virgule, ex : 12,5).%n",
                        min, max);
            }
        }
        return nombre;
    }

    /** Redemande un texte tant qu'il est vide. */
    public static String lireTexte(Scanner sc, String message) {
        System.out.print(message);
        String texte = sc.nextLine().trim();
        while (texte.isEmpty()) {
            System.out.println("Il faut écrire quelque chose.");
            System.out.print(message);
            texte = sc.nextLine().trim();
        }
        return texte;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.FRANCE); // nombres à virgule, quel que soit le PC
        GestionnaireNotes gestionnaire = new GestionnaireNotes();
        int choix;

        do {
            afficherMenu();
            choix = lireEntier(sc, "Ton choix : ");

            switch (choix) {
                case 1:
                    String matiere = lireTexte(sc, "Matière : ");
                    double valeur = lireNombre(sc, "Note sur 20 : ", 0, 20);
                    double coefficient = lireNombre(sc, "Coefficient : ", 0.5, 10);
                    gestionnaire.ajouter(new Note(matiere, valeur, coefficient));
                    break;
                case 2:
                    if (gestionnaire.getNombreNotes() == 0) {
                        System.out.println("Aucune note pour l'instant.");
                    } else {
                        gestionnaire.afficher();
                    }
                    break;
                case 3:
                    if (gestionnaire.getNombreNotes() == 0) {
                        System.out.println("Aucune note pour l'instant.");
                    } else {
                        System.out.printf(Locale.FRANCE, "Moyenne générale : %.2f/20%n",
                                gestionnaire.calculerMoyenne());
                    }
                    break;
                case 4:
                    if (gestionnaire.getNombreNotes() == 0) {
                        System.out.println("Aucune note pour l'instant.");
                    } else {
                        for (String m : gestionnaire.getMatieres()) {
                            System.out.printf(Locale.FRANCE, "%s : %.2f/20%n",
                                    m, gestionnaire.calculerMoyenneMatiere(m));
                        }
                    }
                    break;
                case 5:
                    if (gestionnaire.getNombreNotes() == 0) {
                        System.out.println("Aucune note pour l'instant.");
                    } else {
                        gestionnaire.afficher();
                        int numero = lireEntier(sc, "Numéro de la note à supprimer : ");
                        if (gestionnaire.supprimer(numero)) {
                            System.out.println("Note supprimée.");
                        } else {
                            System.out.println("Ce numéro n'existe pas.");
                        }
                    }
                    break;
                case 0:
                    System.out.println("Au revoir !");
                    break;
                default:
                    System.out.println("Ce choix n'existe pas.");
            }
        } while (choix != 0);
    }
}
