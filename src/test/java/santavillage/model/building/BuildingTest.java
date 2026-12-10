package santavillage.model.building;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import santavillage.exception.BuildingException;
import santavillage.exception.BuildingFullException;
import santavillage.exception.MaintenanceImpossibleException;
import santavillage.exception.ForbiddenCharacterException;
import santavillage.model.enums.Food;
import santavillage.model.enums.Cleanliness;
import santavillage.model.enums.Sex;
import santavillage.model.character.PostalElf;
import santavillage.model.character.VisitingChild;
import santavillage.model.character.ChristmasFairy;
import santavillage.model.character.Elf;
import santavillage.model.character.Werewolf;
import santavillage.model.character.GameCharacter;
import santavillage.model.character.Reindeer;

/**
 * Tests des bâtiments du village
 */
class BuildingTest {

    /** Un chalet refuse l'autre sexe et les créatures */
    @Test
    void singleSexChalet() throws BuildingException {
        Chalet chalet = new Chalet("Chalet", 100, 3, Sex.MALE);
        chalet.welcome(new Elf("Pépin", Sex.MALE, 300));
        assertThrows(ForbiddenCharacterException.class,
                () -> chalet.welcome(new ChristmasFairy("Aurore", Sex.FEMALE, 400)));
        assertThrows(ForbiddenCharacterException.class,
                () -> chalet.welcome(new Reindeer("Tornade", Sex.MALE, 10)));
    }

    /** Un bâtiment plein refuse les nouveaux (capacité 1) */
    @Test
    void fullBuildingRefusesCharacters() throws BuildingException {
        Chalet chalet = new Chalet("Chalet", 100, 1, Sex.MALE);
        chalet.welcome(new Elf("Pépin", Sex.MALE, 300));
        assertThrows(BuildingFullException.class,
                () -> chalet.welcome(new Elf("Grelot", Sex.MALE, 100)));
    }

    /** Un personnage ne peut pas entrer deux fois */
    @Test
    void characterCannotEnterTwice() throws BuildingException {
        Elf elf = new Elf("Pépin", Sex.MALE, 300);
        Chalet chalet = new Chalet("Chalet", 100, 3, Sex.MALE);
        chalet.welcome(elf);
        assertThrows(BuildingException.class, () -> chalet.welcome(elf));
    }

    /** Dans un chalet, on se repose */
    @Test
    void chaletMakesRest() throws BuildingException {
        Elf elf = new Elf("Pépin", Sex.MALE, 300);
        Chalet chalet = new Chalet("Chalet", 100, 3, Sex.MALE);
        chalet.welcome(elf);
        chalet.doActivities();
        assertTrue(elf.isResting());
    }

    /** Un enclos n'accepte qu'un seul type de créature */
    @Test
    void enclosureAcceptsOneCreatureType() throws BuildingException {
        Enclosure enclosure = new Enclosure("Enclos", 100, 4, true);
        enclosure.welcome(new Reindeer("Tornade", Sex.MALE, 10));
        enclosure.welcome(new Reindeer("Comète", Sex.FEMALE, 8));
        assertThrows(ForbiddenCharacterException.class,
                () -> enclosure.welcome(new Werewolf("Fenrir", Sex.MALE, 40)));
        assertThrows(ForbiddenCharacterException.class,
                () -> enclosure.welcome(new Elf("Pépin", Sex.MALE, 300)));
    }

    /** L'atelier fait travailler les lutins et refuse les elfes postiers */
    @Test
    void workshopMakesElvesWork() throws BuildingException {
        Workshop workshop = new Workshop("Atelier", 100, 4);
        Elf elf = new Elf("Pépin", Sex.MALE, 300);
        workshop.welcome(elf);
        assertThrows(ForbiddenCharacterException.class,
                () -> workshop.welcome(new PostalElf("Timbre", Sex.MALE, 90)));
        workshop.doActivities();
        assertTrue(elf.isAtWork());
        assertTrue(elf.getMagic() > GameCharacter.STARTING_MAGIC);
    }

    /** Le bureau de poste n'accepte que les elfes postiers */
    @Test
    void postOfficeOnlyAcceptsPostalElves() throws BuildingException {
        PostOffice postOffice = new PostOffice("Poste", 100, 4);
        postOffice.welcome(new PostalElf("Timbre", Sex.MALE, 90));
        assertThrows(ForbiddenCharacterException.class,
                () -> postOffice.welcome(new Elf("Pépin", Sex.MALE, 300)));
    }

    /** Un enfant se divertit même dans une confiserie */
    @Test
    void childHasFunEverywhere() throws BuildingException {
        CandyShop candyShop = new CandyShop("Confiserie", 100, 4, new Reserve("Réserve", 50, 10));
        VisitingChild child = new VisitingChild("Léa", Sex.FEMALE, 8);
        candyShop.welcome(child);
        candyShop.doActivities();
        assertTrue(child.getMagic() > GameCharacter.STARTING_MAGIC);
    }

    /** La confiserie nourrit avec la nourriture de la réserve */
    @Test
    void candyShopFeedsFromReserve() throws BuildingException {
        Reserve reserve = new Reserve("Réserve", 50, 10);
        reserve.add(Food.COOKIE, 1);
        CandyShop candyShop = new CandyShop("Confiserie", 100, 4, reserve);
        Reindeer reindeer = new Reindeer("Tornade", Sex.MALE, 10);
        reindeer.increaseHunger(40);
        candyShop.welcome(reindeer);
        candyShop.doActivities();
        assertEquals(40 - Food.COOKIE.getNutritionalValue(), reindeer.getHunger());
        assertEquals(0, reserve.getQuantity(Food.COOKIE));
    }

    /** La réserve est limitée (8 demandés, 5 stockés) et n'accueille personne */
    @Test
    void reserveIsLimitedAndWelcomesNobody() {
        Reserve reserve = new Reserve("Réserve", 50, 5);
        assertEquals(5, reserve.add(Food.CANDY, 8));
        assertEquals(Food.CANDY, reserve.takeFood());
        assertEquals(4, reserve.getQuantity(Food.CANDY));
        assertThrows(ForbiddenCharacterException.class,
                () -> reserve.welcome(new Elf("Pépin", Sex.MALE, 3)));
        assertThrows(MaintenanceImpossibleException.class, () -> reserve.maintain());
    }

    /** On n'entretient qu'un bâtiment sale et vide */
    @Test
    void maintenanceNeedsDirtyEmptyBuilding() throws BuildingException {
        ToyShop shop = new ToyShop("Boutique", 100, 4);
        assertThrows(MaintenanceImpossibleException.class, () -> shop.maintain());
        Elf elf = new Elf("Pépin", Sex.MALE, 300);
        shop.welcome(elf);
        shop.dirty();
        shop.dirty();
        assertEquals(Cleanliness.BAD, shop.getCleanliness());
        assertThrows(MaintenanceImpossibleException.class, () -> shop.maintain());
        shop.remove(elf);
        shop.maintain();
        assertEquals(Cleanliness.GOOD, shop.getCleanliness());
    }

    /** L'aire de jeux se salit deux fois plus vite */
    @Test
    void playgroundGetsDirtyFaster() {
        Playground playground = new Playground("Aire", 100, 4);
        playground.dirty();
        assertEquals(Cleanliness.BAD, playground.getCleanliness());
        assertFalse(playground.isIndoor());
    }

    /** Les morts sont retirés avec un itérateur */
    @Test
    void deadRemovedWithIterator() throws BuildingException {
        MagicSchool magicSchool = new MagicSchool("École", 100, 4);
        Elf elf = new Elf("Pépin", Sex.MALE, 300);
        magicSchool.welcome(elf);
        magicSchool.welcome(new Reindeer("Tornade", Sex.MALE, 10));
        elf.die();
        assertEquals(1, magicSchool.removeDead());
        assertFalse(magicSchool.contains(elf));
        assertThrows(ForbiddenCharacterException.class, () -> magicSchool.welcome(elf));
    }

    /** Le stock est générique : il marche aussi avec des chaînes */
    @Test
    void stockIsGeneric() {
        Stock<String> stock = new Stock<String>(3);
        assertEquals(3, stock.add("sapin", 5));
        assertTrue(stock.remove("sapin"));
        assertFalse(stock.remove("étoile"));
        assertEquals(2, stock.getQuantity("sapin"));
    }
}
