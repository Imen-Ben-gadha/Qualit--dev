package santavillage.model.character;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

import santavillage.model.enums.Prank;
import santavillage.model.enums.Food;
import santavillage.model.enums.Sex;
import santavillage.model.enums.CharacterType;

/**
 * Tests des personnages du village
 */
class GameCharacterTest {

    /** Un nouveau personnage a la magie de départ, pas de faim, et il est vivant */
    @Test
    void newCharacterHasStartingMagic() {
        GameCharacter elf = new Elf("Pépin", Sex.MALE, 300);
        assertEquals(GameCharacter.STARTING_MAGIC, elf.getMagic());
        assertEquals(0, elf.getHunger());
        assertTrue(elf.isAlive());
    }

    /** La magie reste entre 0 et MAX (500 dépasse exprès les deux bornes) */
    @Test
    void magicStaysBetweenZeroAndMax() {
        GameCharacter reindeer = new Reindeer("Tornade", Sex.MALE, 10);
        reindeer.increaseMagic(500);
        assertEquals(GameCharacter.MAX, reindeer.getMagic());
        reindeer.decreaseMagic(500);
        assertEquals(0, reindeer.getMagic());
    }

    /** On ne mange pas en se reposant ; 30 de faim moins 25 de gruau donne 5 */
    @Test
    void cannotEatWhileResting() {
        GameCharacter postalElf = new PostalElf("Timbre", Sex.MALE, 90);
        postalElf.increaseHunger(30);
        postalElf.rest();
        assertFalse(postalElf.eat(Food.OATMEAL));
        postalElf.startActivity();
        assertTrue(postalElf.eat(Food.OATMEAL));
        assertEquals(5, postalElf.getHunger());
    }

    /** Travailler augmente la magie de ACTIVITY_GAIN */
    @Test
    void workingIncreasesMagic() {
        PostalElf postalElf = new PostalElf("Timbre", Sex.MALE, 90);
        postalElf.work();
        assertEquals(GameCharacter.STARTING_MAGIC + GameCharacter.ACTIVITY_GAIN, postalElf.getMagic());
        assertTrue(postalElf.isAtWork());
    }

    /** La magie d'un enfant compte double (règle du sujet) */
    @Test
    void childMagicCountsDouble() {
        VisitingChild child = new VisitingChild("Léa", Sex.FEMALE, 8);
        child.haveFun();
        assertEquals(GameCharacter.STARTING_MAGIC + 2 * GameCharacter.ACTIVITY_GAIN, child.getMagic());
    }

    /** Émettre un son rend bruyant, calmer rend silencieux */
    @Test
    void makingSoundMakesNoisy() {
        GameCharacter fairy = new ChristmasFairy("Aurore", Sex.FEMALE, 480);
        fairy.makeSound();
        assertTrue(fairy.isNoisy());
        fairy.calmDown();
        assertFalse(fairy.isNoisy());
    }

    /** Le bonhomme de neige fond après MAX_INDOOR_TURNS tours à l'intérieur */
    @Test
    void snowmanMeltsIndoors() {
        Snowman snowman = new Snowman("Flocon", Sex.MALE, 1);
        for (int i = 0; i < Snowman.MAX_INDOOR_TURNS; i++) {
            assertFalse(snowman.passTurn(true));
        }
        assertTrue(snowman.passTurn(true));
        assertFalse(snowman.isAlive());
    }

    /** Dehors, le bonhomme de neige ne fond jamais */
    @Test
    void snowmanDoesNotMeltOutdoors() {
        Snowman snowman = new Snowman("Flocon", Sex.MALE, 1);
        for (int i = 0; i < 10; i++) {
            assertFalse(snowman.passTurn(false));
        }
        assertEquals(0, snowman.getIndoorTurns());
    }

    /** Une farce aide les humanoïdes et gêne les créatures, pas le farceur */
    @Test
    void prankHelpsHumanoidsAndBothersCreatures() {
        Elf elf = new Elf("Pépin", Sex.MALE, 300);
        VisitingChild child = new VisitingChild("Léa", Sex.FEMALE, 8);
        Reindeer reindeer = new Reindeer("Tornade", Sex.MALE, 10);
        ArrayList<GameCharacter> witnesses = new ArrayList<GameCharacter>();
        witnesses.add(elf);
        witnesses.add(child);
        witnesses.add(reindeer);
        elf.becomePrankster();
        elf.playPrank(Prank.MAGIC_MILK, witnesses);
        assertEquals(GameCharacter.STARTING_MAGIC + 2 * Elf.PRANK_EFFECT, child.getMagic());
        assertEquals(GameCharacter.STARTING_MAGIC - Elf.PRANK_EFFECT, reindeer.getMagic());
        assertEquals(GameCharacter.STARTING_MAGIC, elf.getMagic());
    }

    /** La fabrique crée un objet de la bonne classe */
    @Test
    void factoryCreatesRightType() {
        assertTrue(CharacterFactory.create(CharacterType.WEREWOLF, "Fenrir", Sex.MALE, 40) instanceof Werewolf);
        assertTrue(CharacterFactory.create(CharacterType.ELF, "Pépin", Sex.MALE, 3) instanceof Elf);
        assertTrue(CharacterFactory.create(CharacterType.NORTHERN_SPIRIT, "Borée", Sex.FEMALE, 9)
                instanceof NorthernSpirit);
    }
}
