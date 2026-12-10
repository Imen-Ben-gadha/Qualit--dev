package santavillage.controller;

import java.util.Random;
import java.util.Scanner;

import santavillage.model.enums.AgeCategory;
import santavillage.model.enums.Sex;
import santavillage.model.werewolf.Colony;
import santavillage.model.werewolf.Pack;
import santavillage.model.character.Werewolf;

/**
 * Simulation de la colonie de lycanthropes (TD4), tour par tour
 */
public class ColonySimulation {
    /** 15 tours : trois saisons des amours */
    public static final int MAX_TURNS = 15;

    private final Colony colony;
    private final Scanner scanner;

    /**
     * Constructeur
     *
     * @param colony  colonie simulée
     * @param scanner lecteur du clavier
     */
    public ColonySimulation(Colony colony, Scanner scanner) {
        this.colony = colony;
        this.scanner = scanner;
    }

    /**
     * Crée une colonie de départ : une meute de 6 lycanthropes et un solitaire
     *
     * @param random générateur aléatoire
     * @return la colonie créée
     */
    public static Colony createColony(Random random) {
        Colony colony = new Colony(random);
        Pack pack = new Pack("Meute de la Lune");
        pack.add(new Werewolf("Fenrir", Sex.MALE, 40, AgeCategory.ADULT, 80, 0.4));
        pack.add(new Werewolf("Luna", Sex.FEMALE, 35, AgeCategory.ADULT, 70, 0.3));
        pack.add(new Werewolf("Akela", Sex.MALE, 30, AgeCategory.ADULT, 65, 0.6));
        pack.add(new Werewolf("Raksha", Sex.FEMALE, 28, AgeCategory.ADULT, 55, 0.2));
        pack.add(new Werewolf("Grisou", Sex.MALE, 25, AgeCategory.ADULT, 25, 0.1));
        pack.add(new Werewolf("Vieux-Loup", Sex.MALE, 70, AgeCategory.OLD, 40, 0.1));
        pack.createHierarchy();
        colony.addPack(pack);
        colony.addLoner(new Werewolf("Errant", Sex.MALE, 30, AgeCategory.ADULT, 60, 0.5));
        return colony;
    }

    /**
     * Lance la simulation tour par tour
     */
    public void start() {
        this.colony.displayWerewolves();
        boolean running = true;
        while (running && this.colony.getTurn() < MAX_TURNS) {
            System.out.println();
            System.out.print("Entrée pour le tour suivant, q pour quitter : ");
            if (!this.scanner.hasNextLine() || this.scanner.nextLine().trim().equals("q")) {
                running = false;
            } else {
                System.out.println("========== Colonie : tour " + (this.colony.getTurn() + 1) + " ==========");
                this.colony.playOneTurn();
                this.colony.displayWerewolves();
            }
        }
        System.out.println("Fin de la simulation de la colonie.");
    }
}
