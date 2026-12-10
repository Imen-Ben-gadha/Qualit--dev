package villageperenoel.controleur;

import java.util.Random;
import java.util.Scanner;

import villageperenoel.modele.enums.CategorieAge;
import villageperenoel.modele.enums.Sexe;
import villageperenoel.modele.lycanthrope.Colonie;
import villageperenoel.modele.lycanthrope.Meute;
import villageperenoel.modele.personnage.Lycanthrope;

/**
 * Simulation de la colonie de lycanthropes (TD4), tour par tour
 */
public class SimulationColonie {
    /** 15 tours : trois saisons des amours */
    public static final int TOURS_MAX = 15;

    private final Colonie colonie;
    private final Scanner scanner;

    /**
     * Constructeur
     *
     * @param colonie  colonie simulée
     * @param scanner lecteur du clavier
     */
    public SimulationColonie(Colonie colonie, Scanner scanner) {
        this.colonie = colonie;
        this.scanner = scanner;
    }

    /**
     * Crée une colonie de départ : une meute de 6 lycanthropes et un solitaire
     *
     * @param aleatoire générateur aléatoire
     * @return la colonie créée
     */
    public static Colonie creerColonie(Random aleatoire) {
        Colonie colonie = new Colonie(aleatoire);
        Meute meute = new Meute("Meute de la Lune");
        meute.ajouter(new Lycanthrope("Fenrir", Sexe.MALE, 40, CategorieAge.ADULTE, 80, 0.4));
        meute.ajouter(new Lycanthrope("Luna", Sexe.FEMELLE, 35, CategorieAge.ADULTE, 70, 0.3));
        meute.ajouter(new Lycanthrope("Akela", Sexe.MALE, 30, CategorieAge.ADULTE, 65, 0.6));
        meute.ajouter(new Lycanthrope("Raksha", Sexe.FEMELLE, 28, CategorieAge.ADULTE, 55, 0.2));
        meute.ajouter(new Lycanthrope("Grisou", Sexe.MALE, 25, CategorieAge.ADULTE, 25, 0.1));
        meute.ajouter(new Lycanthrope("Vieux-Loup", Sexe.MALE, 70, CategorieAge.VIEUX, 40, 0.1));
        meute.creerHierarchie();
        colonie.ajouterMeute(meute);
        colonie.ajouterSolitaire(new Lycanthrope("Errant", Sexe.MALE, 30, CategorieAge.ADULTE, 60, 0.5));
        return colonie;
    }

    /**
     * Lance la simulation tour par tour
     */
    public void lancer() {
        this.colonie.afficherLycanthropes();
        boolean enCours = true;
        while (enCours && this.colonie.getTour() < TOURS_MAX) {
            System.out.println();
            System.out.print("Entrée pour le tour suivant, q pour quitter : ");
            if (!this.scanner.hasNextLine() || this.scanner.nextLine().trim().equals("q")) {
                enCours = false;
            } else {
                System.out.println("========== Colonie : tour " + (this.colonie.getTour() + 1) + " ==========");
                this.colonie.jouerUnTour();
                this.colonie.afficherLycanthropes();
            }
        }
        System.out.println("Fin de la simulation de la colonie.");
    }
}
