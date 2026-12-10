package villageperenoel.controleur;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import java.util.Scanner;

import org.junit.jupiter.api.Test;

import villageperenoel.exception.BatimentException;
import villageperenoel.exception.VillageException;
import villageperenoel.modele.enums.Sexe;
import villageperenoel.modele.personnage.ElfePostier;
import villageperenoel.modele.personnage.Lycanthrope;
import villageperenoel.modele.village.Village;

/**
 * Tests de la simulation du village et du menu
 */
class SimulationTest {

    /** Le village de départ a 14 personnages et tient dans sa superficie */
    @Test
    void villageDeDepartA14Personnages() throws VillageException, BatimentException {
        Village village = CreationVillage.creerVillage();
        assertEquals(14, village.getNombrePersonnages());
        assertTrue(village.getSuperficieOccupee() <= village.getSuperficieMax());
    }

    /** Dix tours d'événements se déroulent sans erreur */
    @Test
    void evenementsDuTourSansErreur() throws VillageException, BatimentException {
        Village village = CreationVillage.creerVillage();
        Simulation simulation = new Simulation(village, new Menu(new Scanner("")), new Random(1));
        for (int i = 0; i < 10; i++) {
            simulation.jouerEvenements();
        }
        assertTrue(village.getMagieTotale() > 0);
    }

    /** Taper 9 quitte la partie au premier tour */
    @Test
    void partieFinitQuandLeJoueurQuitte() throws VillageException, BatimentException {
        Village village = CreationVillage.creerVillage();
        Simulation simulation = new Simulation(village, new Menu(new Scanner("9\n")), new Random(1));
        simulation.lancer();
        assertEquals(1, simulation.getTour());
    }

    /** La partie finit au plus tard après TOURS_MAX tours */
    @Test
    void partieFinitAuPlusTardLaNuitDeNoel() throws VillageException, BatimentException {
        Village village = CreationVillage.creerVillage();
        String saisies = "0\n".repeat(Simulation.TOURS_MAX);
        Simulation simulation = new Simulation(village, new Menu(new Scanner(saisies)), new Random(3));
        simulation.lancer();
        assertTrue(simulation.estGagne() || simulation.estPerdu());
        assertTrue(simulation.getTour() <= Simulation.TOURS_MAX);
    }

    /**
     * Saisies : 1 = village, 3 = classement, 4 = horloge, abc = saisie invalide,
     * 5 puis 3 = examiner la réserve, 7 = transférer de l'atelier (11) le personnage 1
     * vers le Chalet des Sapins (4), puis 0 = fin du tour
     */
    @Test
    void menuPermetDExaminerEtDeTransferer() throws VillageException, BatimentException {
        Village village = CreationVillage.creerVillage();
        String saisies = "1\n3\n4\nabc\n5\n3\n7\n11\n1\n4\n0\n";
        Menu menu = new Menu(new Scanner(saisies));
        assertTrue(menu.jouer(village, Simulation.ACTIONS_PAR_TOUR));
        assertEquals(2, village.getBatiments().get(3).getNombrePersonnages());
    }

    /** Un humanoïde au repos ou bruyant se fait plus facilement dévorer */
    @Test
    void humanoideAuReposEstUneProieFacile() {
        Lycanthrope lycanthrope = new Lycanthrope("Fenrir", Sexe.MALE, 40);
        ElfePostier elfePostier = new ElfePostier("Timbre", Sexe.MALE, 90);
        int chanceActif = Simulation.chanceDevorer(lycanthrope, elfePostier);
        elfePostier.emettreSon();
        int chanceBruyant = Simulation.chanceDevorer(lycanthrope, elfePostier);
        elfePostier.seReposer();
        int chanceRepos = Simulation.chanceDevorer(lycanthrope, elfePostier);
        assertTrue(chanceActif < chanceBruyant && chanceBruyant < chanceRepos);
        assertFalse(elfePostier.isAuTravail());
    }

    /** La simulation de la colonie s'arrête quand on tape q */
    @Test
    void simulationColonieSArreteSurQ() {
        SimulationColonie simulation = new SimulationColonie(SimulationColonie.creerColonie(new Random(1)),
                new Scanner("\n\nq\n"));
        simulation.lancer();
        assertTrue(true);
    }
}
