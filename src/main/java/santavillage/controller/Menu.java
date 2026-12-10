package santavillage.controller;

import java.util.ArrayList;
import java.util.Scanner;

import santavillage.exception.BuildingException;
import santavillage.model.building.Building;
import santavillage.model.character.GameCharacter;
import santavillage.model.village.Santa;
import santavillage.model.village.Village;

/**
 * Menu en ligne de commande permettant à l'utilisateur de diriger le Père Noël
 */
public class Menu {
    private static final int INVALID_CHOICE = -1;
    /** 9 et pas 0 pour ne pas quitter par erreur (0 finit le tour) */
    private static final int QUIT_CHOICE = 9;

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
     * @param actionCount nombre d'actions du Père Noël pour ce tour
     * @return faux si le joueur veut quitter la partie
     */
    public boolean play(Village village, int actionCount) {
        int remainingActions = actionCount;
        while (remainingActions > 0) {
            this.displayMenu(remainingActions);
            int choice = this.readNumber();
            switch (choice) {
                case 1:
                    System.out.println(village);
                    break;
                case 2:
                    village.displayCharacters();
                    break;
                case 3:
                    village.displayRanking();
                    break;
                case 4:
                    System.out.println(village.getClockTower().tellTime(village.getClock())
                            + " Magie totale : " + village.getTotalMagic());
                    break;
                case 5:
                    if (this.examine(village)) {
                        remainingActions = remainingActions - 1;
                    }
                    break;
                case 6:
                    if (this.maintain(village)) {
                        remainingActions = remainingActions - 1;
                    }
                    break;
                case 7:
                    if (this.transfer(village)) {
                        remainingActions = remainingActions - 1;
                    }
                    break;
                case 0:
                    remainingActions = 0;
                    break;
                case QUIT_CHOICE:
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
    private void displayMenu(int remainingActions) {
        System.out.println();
        System.out.println("--- Père Noël : " + remainingActions + " action(s) restante(s) ---");
        System.out.println("1. Afficher le village");
        System.out.println("2. Afficher tous les personnages");
        System.out.println("3. Classement des personnages par magie");
        System.out.println("4. Regarder la tour de l'horloge");
        System.out.println("5. Examiner un bâtiment (1 action)");
        System.out.println("6. Demander l'entretien d'un bâtiment (1 action)");
        System.out.println("7. Transférer un personnage (1 action)");
        System.out.println("0. Finir le tour");
        System.out.println(QUIT_CHOICE + ". Quitter la partie");
        System.out.print("Votre choix : ");
    }

    /**
     * Le Père Noël examiner un bâtiment choisi par le joueur
     */
    private boolean examine(Village village) {
        Building building = this.chooseBuilding(village);
        if (building == null) {
            return false;
        }
        Santa.getInstance().examine(building);
        return true;
    }

    /**
     * Le Père Noël demande l'entretien d'un bâtiment choisi par le joueur
     */
    private boolean maintain(Village village) {
        Building building = this.chooseBuilding(village);
        if (building == null) {
            return false;
        }
        try {
            Santa.getInstance().requestMaintenance(building);
            System.out.println(building.getName() + " est propre.");
            return true;
        } catch (BuildingException e) {
            System.out.println("Impossible : " + e.getMessage());
            return false;
        }
    }

    /**
     * Le Père Noël transfère un personnage choisi par le joueur
     */
    private boolean transfer(Village village) {
        System.out.println("Bâtiment de départ :");
        Building departure = this.chooseBuilding(village);
        if (departure == null || departure.isEmpty()) {
            System.out.println("Aucun personnage à déplacer.");
            return false;
        }
        ArrayList<GameCharacter> characters = departure.getCharacters();
        for (int i = 0; i < characters.size(); i++) {
            System.out.println((i + 1) + ". " + characters.get(i));
        }
        System.out.print("Personnage : ");
        int number = this.readNumber();
        if (number < 1 || number > characters.size()) {
            System.out.println("Personnage invalide.");
            return false;
        }
        GameCharacter character = characters.get(number - 1);
        System.out.println("Bâtiment d'arrivée :");
        Building arrival = this.chooseBuilding(village);
        if (arrival == null) {
            return false;
        }
        try {
            Santa.getInstance().transfer(character, departure, arrival);
            return true;
        } catch (BuildingException e) {
            System.out.println("Impossible : " + e.getMessage());
            return false;
        }
    }

    /**
     * Affiche les bâtiments et demande au joueur d'en choisir un
     *
     * @return le bâtiment choisi, ou null si le numéro est invalide
     */
    private Building chooseBuilding(Village village) {
        ArrayList<Building> buildings = village.getBuildings();
        for (int i = 0; i < buildings.size(); i++) {
            System.out.println((i + 1) + ". " + buildings.get(i));
        }
        System.out.print("Numéro du bâtiment : ");
        int number = this.readNumber();
        if (number < 1 || number > buildings.size()) {
            System.out.println("Bâtiment invalide.");
            return null;
        }
        return buildings.get(number - 1);
    }

    /**
     * Lit un nombre au clavier
     *
     * @return le nombre lu, ou INVALID_CHOICE si ce n'est pas un nombre
     */
    private int readNumber() {
        if (!this.scanner.hasNextLine()) {
            return QUIT_CHOICE;
        }
        String line = this.scanner.nextLine();
        try {
            return Integer.parseInt(line.trim());
        } catch (NumberFormatException e) {
            return INVALID_CHOICE;
        }
    }
}
