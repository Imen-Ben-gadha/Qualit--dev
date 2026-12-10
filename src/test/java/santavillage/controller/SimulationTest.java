package santavillage.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import java.util.Scanner;

import org.junit.jupiter.api.Test;

import santavillage.exception.BuildingException;
import santavillage.exception.VillageException;
import santavillage.model.enums.Sex;
import santavillage.model.character.PostalElf;
import santavillage.model.character.Werewolf;
import santavillage.model.village.Village;

/**
 * Tests de la simulation du village et du menu
 */
class SimulationTest {

    /** Le village de départ a 14 personnages et tient dans sa superficie */
    @Test
    void startingVillageHas14Characters() throws VillageException, BuildingException {
        Village village = VillageBuilder.createVillage();
        assertEquals(14, village.getCharacterCount());
        assertTrue(village.getOccupiedArea() <= village.getMaxArea());
    }

    /** Dix tours d'événements se déroulent sans erreur */
    @Test
    void turnEventsWithoutError() throws VillageException, BuildingException {
        Village village = VillageBuilder.createVillage();
        Simulation simulation = new Simulation(village, new Menu(new Scanner("")), new Random(1));
        for (int i = 0; i < 10; i++) {
            simulation.playEvents();
        }
        assertTrue(village.getTotalMagic() > 0);
    }

    /** Taper 9 quitte la partie au premier tour */
    @Test
    void gameEndsWhenPlayerQuits() throws VillageException, BuildingException {
        Village village = VillageBuilder.createVillage();
        Simulation simulation = new Simulation(village, new Menu(new Scanner("9\n")), new Random(1));
        simulation.start();
        assertEquals(1, simulation.getTurn());
    }

    /** La partie finit au plus tard après MAX_TURNS tours */
    @Test
    void gameEndsAtLatestOnChristmasNight() throws VillageException, BuildingException {
        Village village = VillageBuilder.createVillage();
        String inputs = "0\n".repeat(Simulation.MAX_TURNS);
        Simulation simulation = new Simulation(village, new Menu(new Scanner(inputs)), new Random(3));
        simulation.start();
        assertTrue(simulation.isWon() || simulation.isLost());
        assertTrue(simulation.getTurn() <= Simulation.MAX_TURNS);
    }

    /**
     * Saisies : 1 = village, 3 = classement, 4 = horloge, abc = saisie invalide,
     * 5 puis 3 = examiner la réserve, 7 = transférer de l'atelier (11) le personnage 1
     * vers le Chalet des Sapins (4), puis 0 = fin du tour
     */
    @Test
    void menuAllowsExaminingAndTransferring() throws VillageException, BuildingException {
        Village village = VillageBuilder.createVillage();
        String inputs = "1\n3\n4\nabc\n5\n3\n7\n11\n1\n4\n0\n";
        Menu menu = new Menu(new Scanner(inputs));
        assertTrue(menu.play(village, Simulation.ACTIONS_PER_TURN));
        assertEquals(2, village.getBuildings().get(3).getCharacterCount());
    }

    /** Un humanoïde au repos ou bruyant se fait plus facilement dévorer */
    @Test
    void restingHumanoidIsEasyPrey() {
        Werewolf werewolf = new Werewolf("Fenrir", Sex.MALE, 40);
        PostalElf postalElf = new PostalElf("Timbre", Sex.MALE, 90);
        int activeChance = Simulation.devourChance(werewolf, postalElf);
        postalElf.makeSound();
        int noisyChance = Simulation.devourChance(werewolf, postalElf);
        postalElf.rest();
        int restChance = Simulation.devourChance(werewolf, postalElf);
        assertTrue(activeChance < noisyChance && noisyChance < restChance);
        assertFalse(postalElf.isAtWork());
    }

    /** La simulation de la colonie s'arrête quand on tape q */
    @Test
    void colonySimulationStopsOnQ() {
        ColonySimulation simulation = new ColonySimulation(ColonySimulation.createColony(new Random(1)),
                new Scanner("\n\nq\n"));
        simulation.start();
        assertTrue(true);
    }
}
