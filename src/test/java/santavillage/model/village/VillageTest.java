package santavillage.model.village;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

import santavillage.exception.BuildingException;
import santavillage.exception.ForbiddenCharacterException;
import santavillage.exception.VillageException;
import santavillage.model.building.Workshop;
import santavillage.model.building.Chalet;
import santavillage.model.building.SantaHouse;
import santavillage.model.building.ClockTower;
import santavillage.model.enums.Sex;
import santavillage.model.character.MagicComparator;
import santavillage.model.character.ChristmasFairy;
import santavillage.model.character.Elf;
import santavillage.model.character.GameCharacter;
import santavillage.util.Sorting;

/**
 * Tests du village, du Père Noël, de l'horloge et du tri
 */
class VillageTest {

    /** Singleton : il n'y a qu'un seul Père Noël */
    @Test
    void thereIsOnlyOneSanta() {
        assertSame(Santa.getInstance(), Santa.getInstance());
        assertSame(Santa.getInstance(), new Village("V", 100, 10).getSanta());
    }

    /** On ne peut pas construire deux maisons du Père Noël */
    @Test
    void santaHouseIsUnique() throws VillageException {
        Village village = new Village("V", 1000, 10);
        village.build(new SantaHouse("Maison", 100));
        assertThrows(VillageException.class, () -> village.build(new SantaHouse("Autre", 100)));
    }

    /** Le village refuse un bâtiment trop grand ou trop de places */
    @Test
    void areaAndCapacityAreLimited() throws VillageException {
        Village village = new Village("V", 300, 5);
        village.build(new Workshop("A1", 200, 4));
        assertThrows(VillageException.class, () -> village.build(new Workshop("A2", 200, 1)));
        assertThrows(VillageException.class, () -> village.build(new Workshop("A3", 50, 2)));
    }

    /** La tour de l'horloge additionne la magie des personnages */
    @Test
    void clockTowerCountsMagic() throws VillageException, BuildingException {
        Village village = new Village("V", 1000, 10);
        village.build(new ClockTower("Tour", 10));
        Workshop workshop = new Workshop("Atelier", 100, 4);
        village.build(workshop);
        Elf elf = new Elf("Pépin", Sex.MALE, 300);
        workshop.welcome(elf);
        workshop.welcome(new ChristmasFairy("Aurore", Sex.FEMALE, 400));
        assertEquals(2, village.getCharacterCount());
        assertEquals(2 * GameCharacter.STARTING_MAGIC, village.getTotalMagic());
        assertSame(workshop, village.findBuilding(elf));
    }

    /** Un transfert refusé laisse le personnage à sa place */
    @Test
    void refusedTransferKeepsCharacter() throws BuildingException {
        Workshop workshop = new Workshop("Atelier", 100, 4);
        Chalet chalet = new Chalet("Chalet", 100, 4, Sex.MALE);
        ChristmasFairy fairy = new ChristmasFairy("Aurore", Sex.FEMALE, 400);
        workshop.welcome(fairy);
        assertThrows(ForbiddenCharacterException.class,
                () -> Santa.getInstance().transfer(fairy, workshop, chalet));
        assertTrue(workshop.contains(fairy));
    }

    /** Un transfert réussi déplace le personnage */
    @Test
    void transferMovesCharacter() throws BuildingException {
        Workshop workshop = new Workshop("Atelier", 100, 4);
        Chalet chalet = new Chalet("Chalet", 100, 4, Sex.MALE);
        Elf elf = new Elf("Pépin", Sex.MALE, 300);
        workshop.welcome(elf);
        Santa.getInstance().transfer(elf, workshop, chalet);
        assertTrue(chalet.contains(elf));
        assertTrue(workshop.isEmpty());
        assertThrows(BuildingException.class, () -> Santa.getInstance().transfer(elf, workshop, chalet));
    }

    /** Le tri par insertion range les personnages par magie croissante */
    @Test
    void insertionSortRanksByMagic() {
        Elf a = new Elf("A", Sex.MALE, 1);
        Elf b = new Elf("B", Sex.MALE, 1);
        Elf c = new Elf("C", Sex.MALE, 1);
        a.increaseMagic(30);
        c.decreaseMagic(30);
        ArrayList<GameCharacter> list = new ArrayList<GameCharacter>();
        list.add(a);
        list.add(b);
        list.add(c);
        Sorting.insertionSort(list, new MagicComparator());
        assertSame(c, list.get(0));
        assertSame(b, list.get(1));
        assertSame(a, list.get(2));
    }

    /** L'horloge commence à 8h00 et avance de 10 minutes */
    @Test
    void clockAdvances() {
        Clock clock = new Clock();
        assertEquals("8h00", clock.getTime());
        clock.advance();
        assertEquals("8h10", clock.getTime());
        clock.stop();
        assertTrue(!clock.isRunning());
    }
}
