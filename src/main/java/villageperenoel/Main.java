package villageperenoel;

import java.util.Random;
import java.util.Scanner;

import villageperenoel.controleur.CreationVillage;
import villageperenoel.controleur.Menu;
import villageperenoel.controleur.Simulation;
import villageperenoel.controleur.SimulationColonie;
import villageperenoel.exception.BatimentException;
import villageperenoel.exception.VillageException;
import villageperenoel.modele.lycanthrope.Colonie;
import villageperenoel.modele.village.Horloge;
import villageperenoel.modele.village.Village;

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
        String choix = "";
        if (scanner.hasNextLine()) {
            choix = scanner.nextLine().trim();
        }
        if (choix.equals("2")) {
            lancerColonie(scanner);
        } else {
            lancerVillage(scanner);
        }
        scanner.close();
    }

    /**
     * Lance le TD3 : le village, avec l'horloge dans un thread à part
     */
    private static void lancerVillage(Scanner scanner) {
        try {
            Village village = CreationVillage.creerVillage();

            Horloge horloge = village.getHorloge();
            Thread threadHorloge = new Thread(horloge);
            threadHorloge.start();

            System.out.println("Bienvenue au " + village.getNom() + " !");
            Simulation simulation = new Simulation(village, new Menu(scanner), new Random());
            simulation.lancer();

            horloge.arreter();
        } catch (VillageException e) {
            System.out.println("Erreur de création du village : " + e.getMessage());
        } catch (BatimentException e) {
            System.out.println("Erreur de placement d'un personnage : " + e.getMessage());
        }
    }

    /**
     * Lance le TD4 : la colonie de lycanthropes
     */
    private static void lancerColonie(Scanner scanner) {
        Colonie colonie = SimulationColonie.creerColonie(new Random());
        SimulationColonie simulation = new SimulationColonie(colonie, scanner);
        simulation.lancer();
    }
}
