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
        System.out.println("0 : Quitter");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GestionnaireNotes gestionnaire = new GestionnaireNotes();
        int choix;

        do {
            afficherMenu();
            System.out.print("Ton choix : ");
            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {
                case 1:
                    System.out.print("Matière : ");
                    String matiere = sc.nextLine();
                    System.out.print("Note sur 20 : ");
                    double valeur = sc.nextDouble();
                    System.out.print("Coefficient : ");
                    double coefficient = sc.nextDouble();
                    gestionnaire.ajouter(new Note(matiere, valeur, coefficient));
                    break;
                case 2:
                    gestionnaire.afficher();
                    break;
                case 3:
                    System.out.println("Moyenne générale : " + gestionnaire.calculerMoyenne());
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
