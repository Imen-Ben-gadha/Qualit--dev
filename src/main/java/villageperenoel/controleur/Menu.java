package villageperenoel.controleur;

import java.util.ArrayList;
import java.util.Scanner;

import villageperenoel.exception.BatimentException;
import villageperenoel.modele.batiment.Batiment;
import villageperenoel.modele.personnage.Personnage;
import villageperenoel.modele.village.PereNoel;
import villageperenoel.modele.village.Village;

/**
 * Menu en ligne de commande permettant à l'utilisateur de diriger le Père Noël
 */
public class Menu {
    private static final int CHOIX_INVALIDE = -1;
    /** 9 et pas 0 pour ne pas quitter par erreur (0 finit le tour) */
    private static final int CHOIX_QUITTER = 9;

    private final Scanner scanner;

    /**
     * Constructeur
     *
     * @param scanner lecteur de l'entrée clavier
     */
    public Menu(Scanner scanner) {
        this.scanner = scanner;
    }

    /**
     * Tour du joueur : il dispose d'un nombre limité d'actions
     * Les affichages (choix 1 à 4) ne coûtent pas d'action
     *
     * @param village     village à gérer
     * @param nombreActions nombre d'actions du Père Noël pour ce tour
     * @return faux si le joueur veut quitter la partie
     */
    public boolean jouer(Village village, int nombreActions) {
        int actionsRestantes = nombreActions;
        while (actionsRestantes > 0) {
            this.afficherMenu(actionsRestantes);
            int choix = this.lireNombre();
            switch (choix) {
                case 1:
                    System.out.println(village);
                    break;
                case 2:
                    village.afficherPersonnages();
                    break;
                case 3:
                    village.afficherClassement();
                    break;
                case 4:
                    System.out.println(village.getTourHorloge().donnerHeure(village.getHorloge())
                            + " Magie totale : " + village.getMagieTotale());
                    break;
                case 5:
                    if (this.examiner(village)) {
                        actionsRestantes = actionsRestantes - 1;
                    }
                    break;
                case 6:
                    if (this.entretenir(village)) {
                        actionsRestantes = actionsRestantes - 1;
                    }
                    break;
                case 7:
                    if (this.transferer(village)) {
                        actionsRestantes = actionsRestantes - 1;
                    }
                    break;
                case 0:
                    actionsRestantes = 0;
                    break;
                case CHOIX_QUITTER:
                    return false;
                default:
                    System.out.println("Choix invalide.");
                    break;
            }
        }
        return true;
    }

    /**
     * Affiche les choix du menu
     */
    private void afficherMenu(int actionsRestantes) {
        System.out.println();
        System.out.println("--- Père Noël : " + actionsRestantes + " action(s) restante(s) ---");
        System.out.println("1. Afficher le village");
        System.out.println("2. Afficher tous les personnages");
        System.out.println("3. Classement des personnages par magie");
        System.out.println("4. Regarder la tour de l'horloge");
        System.out.println("5. Examiner un bâtiment (1 action)");
        System.out.println("6. Demander l'entretien d'un bâtiment (1 action)");
        System.out.println("7. Transférer un personnage (1 action)");
        System.out.println("0. Finir le tour");
        System.out.println(CHOIX_QUITTER + ". Quitter la partie");
        System.out.print("Votre choix : ");
    }

    /**
     * Le Père Noël examiner un bâtiment choisi par le joueur
     */
    private boolean examiner(Village village) {
        Batiment batiment = this.choisirBatiment(village);
        if (batiment == null) {
            return false;
        }
        PereNoel.getInstance().examiner(batiment);
        return true;
    }

    /**
     * Le Père Noël demande l'entretien d'un bâtiment choisi par le joueur
     */
    private boolean entretenir(Village village) {
        Batiment batiment = this.choisirBatiment(village);
        if (batiment == null) {
            return false;
        }
        try {
            PereNoel.getInstance().demanderEntretien(batiment);
            System.out.println(batiment.getNom() + " est propre.");
            return true;
        } catch (BatimentException e) {
            System.out.println("Impossible : " + e.getMessage());
            return false;
        }
    }

    /**
     * Le Père Noël transfère un personnage choisi par le joueur
     */
    private boolean transferer(Village village) {
        System.out.println("Bâtiment de départ :");
        Batiment depart = this.choisirBatiment(village);
        if (depart == null || depart.estVide()) {
            System.out.println("Aucun personnage à déplacer.");
            return false;
        }
        ArrayList<Personnage> personnages = depart.getPersonnages();
        for (int i = 0; i < personnages.size(); i++) {
            System.out.println((i + 1) + ". " + personnages.get(i));
        }
        System.out.print("Personnage : ");
        int numero = this.lireNombre();
        if (numero < 1 || numero > personnages.size()) {
            System.out.println("Personnage invalide.");
            return false;
        }
        Personnage personnage = personnages.get(numero - 1);
        System.out.println("Bâtiment d'arrivée :");
        Batiment arrivee = this.choisirBatiment(village);
        if (arrivee == null) {
            return false;
        }
        try {
            PereNoel.getInstance().transferer(personnage, depart, arrivee);
            return true;
        } catch (BatimentException e) {
            System.out.println("Impossible : " + e.getMessage());
            return false;
        }
    }

    /**
     * Affiche les bâtiments et demande au joueur d'en choisir un
     *
     * @return le bâtiment choisi, ou null si le numéro est invalide
     */
    private Batiment choisirBatiment(Village village) {
        ArrayList<Batiment> batiments = village.getBatiments();
        for (int i = 0; i < batiments.size(); i++) {
            System.out.println((i + 1) + ". " + batiments.get(i));
        }
        System.out.print("Numéro du bâtiment : ");
        int numero = this.lireNombre();
        if (numero < 1 || numero > batiments.size()) {
            System.out.println("Bâtiment invalide.");
            return null;
        }
        return batiments.get(numero - 1);
    }

    /**
     * Lit un nombre au clavier
     *
     * @return le nombre lu, ou CHOIX_INVALIDE si ce n'est pas un nombre
     */
    private int lireNombre() {
        if (!this.scanner.hasNextLine()) {
            return CHOIX_QUITTER;
        }
        String ligne = this.scanner.nextLine();
        try {
            return Integer.parseInt(ligne.trim());
        } catch (NumberFormatException e) {
            return CHOIX_INVALIDE;
        }
    }
}
