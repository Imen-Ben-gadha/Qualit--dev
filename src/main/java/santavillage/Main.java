package santavillage;

import java.util.Random;
import java.util.Scanner;

import santavillage.controller.VillageBuilder;
import santavillage.controller.Menu;
import santavillage.controller.Simulation;
import santavillage.controller.ColonySimulation;
import santavillage.exception.BuildingException;
import santavillage.exception.VillageException;
import santavillage.model.werewolf.Colony;
import santavillage.model.village.Clock;
import santavillage.model.village.Village;

/**
 * Point d'entrée de l'application : on choisit la simulation à lancer
 */
public class Main {

    /**
     * Méthode principale
     *
     * @param args arguments (non utilisés)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("1. Village du Père Noël (TD3)");
        System.out.println("2. Colonie de lycanthropes (TD4)");
        System.out.print("Votre choix : ");
        String choice = "";
        if (scanner.hasNextLine()) {
            choice = scanner.nextLine().trim();
        }
        if (choice.equals("2")) {
            startColony(scanner);
        } else {
            startVillage(scanner);
        }
        scanner.close();
    }

    /**
     * Lance le TD3 : le village, avec l'horloge dans un thread à part
     */
    private static void startVillage(Scanner scanner) {
        try {
            Village village = VillageBuilder.createVillage();

            Clock clock = village.getClock();
            Thread clockThread = new Thread(clock);
            clockThread.start();

            System.out.println("Bienvenue au " + village.getName() + " !");
            Simulation simulation = new Simulation(village, new Menu(scanner), new Random());
            simulation.start();

            clock.stop();
        } catch (VillageException e) {
            System.out.println("Erreur de création du village : " + e.getMessage());
        } catch (BuildingException e) {
            System.out.println("Erreur de placement d'un personnage : " + e.getMessage());
        }
    }

    /**
     * Lance le TD4 : la colonie de lycanthropes
     */
    private static void startColony(Scanner scanner) {
        Colony colony = ColonySimulation.createColony(new Random());
        ColonySimulation simulation = new ColonySimulation(colony, scanner);
        simulation.start();
    }
}
