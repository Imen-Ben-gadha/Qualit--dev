package santavillage.model.werewolf;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import santavillage.controller.ColonySimulation;
import santavillage.model.enums.AgeCategory;
import santavillage.model.enums.Rank;
import santavillage.model.enums.Sex;
import santavillage.model.enums.HowlType;
import santavillage.model.character.Werewolf;

/**
 * Tests du TD4 : lycanthropes, meute, couple α, hurlements et colonie
 */
class PackTest {
    private Pack pack;
    private Werewolf fenrir;
    private Werewolf luna;
    private Werewolf akela;
    private Werewolf grisou;
    private Werewolf raksha;

    /** Meute recréée avant chaque test, pour que les tests soient indépendants */
    @BeforeEach
    void createPack() {
        this.pack = new Pack("Meute test");
        this.fenrir = new Werewolf("Fenrir", Sex.MALE, 40, AgeCategory.ADULT, 80, 0.4);
        this.luna = new Werewolf("Luna", Sex.FEMALE, 35, AgeCategory.ADULT, 70, 0.3);
        this.akela = new Werewolf("Akela", Sex.MALE, 30, AgeCategory.ADULT, 65, 0.6);
        this.grisou = new Werewolf("Grisou", Sex.MALE, 25, AgeCategory.ADULT, 20, 0.1);
        this.raksha = new Werewolf("Raksha", Sex.FEMALE, 28, AgeCategory.ADULT, 55, 0.2);
        this.pack.add(this.fenrir);
        this.pack.add(this.luna);
        this.pack.add(this.akela);
        this.pack.add(this.grisou);
        this.pack.add(this.raksha);
        this.pack.createHierarchy();
    }

    /** Les plus forts de chaque sexe forment le couple α, les suivants sont β */
    @Test
    void hierarchyStartsWithAlphaCouple() {
        assertSame(this.fenrir, this.pack.getCouple().getMale());
        assertSame(this.luna, this.pack.getCouple().getFemale());
        assertEquals(Rank.ALPHA, this.fenrir.getRank());
        assertEquals(Rank.BETA, this.akela.getRank());
        assertEquals(Rank.BETA, this.raksha.getRank());
    }

    /** Grisou (force 20) est sous 60 % de la moyenne : il est ω */
    @Test
    void weakAdultIsOmega() {
        assertEquals(Rank.OMEGA, this.grisou.getRank());
    }

    /**
     * Fenrir (mâle α) a un niveau de 106 : Akela doit le dépasser pour le dominer
     */
    @Test
    void dominatingAlphaMaleCreatesNewCouple() {
        for (int i = 0; i < 10; i++) {
            this.akela.increaseDomination();
        }
        assertTrue(this.akela.getLevel() > this.fenrir.getLevel());
        assertTrue(this.pack.attemptDomination(this.akela, this.fenrir));
        assertEquals(Rank.ALPHA, this.akela.getRank());
        assertEquals(Rank.BETA, this.fenrir.getRank());
        assertSame(this.akela, this.pack.getCouple().getMale());
    }

    /** Un α qui domine un inférieur garde son rang */
    @Test
    void alphaDominatingInferiorKeepsRank() {
        assertTrue(this.pack.attemptDomination(this.fenrir, this.akela));
        assertEquals(Rank.ALPHA, this.fenrir.getRank());
        assertEquals(Rank.BETA, this.akela.getRank());
    }

    /** Une domination ratée fait baisser le facteur de domination */
    @Test
    void failedDominationLowersFactor() {
        assertFalse(this.pack.attemptDomination(this.akela, this.fenrir));
        assertEquals(-1, this.akela.getDominationFactor());
    }

    /** La femelle α ne peut pas être dominée */
    @Test
    void alphaFemaleCannotBeDominated() {
        assertFalse(this.pack.attemptDomination(this.raksha, this.luna));
        assertEquals(0, this.raksha.getDominationFactor());
    }

    /** Sous -3 de domination, on perd un rang */
    @Test
    void lowDominationFactorLosesRank() {
        Werewolf other = new Werewolf("Baloo", Sex.MALE, 30, AgeCategory.ADULT, 64, 0.2);
        this.pack.add(other);
        other.setRank(Rank.BETA);
        for (int i = 0; i < 4; i++) {
            other.decreaseDomination();
        }
        this.pack.decreaseRanks();
        assertEquals(Rank.GAMMA, other.getRank());
    }

    /** Le dernier de son sexe à un rang le garde */
    @Test
    void lastOfItsSexKeepsRank() {
        for (int i = 0; i < 4; i++) {
            this.raksha.decreaseDomination();
        }
        this.pack.decreaseRanks();
        assertEquals(Rank.BETA, this.raksha.getRank());
    }

    /** Quitter la meute rend solitaire et sans rang */
    @Test
    void leavingPackMakesLoner() {
        this.akela.leavePack();
        assertTrue(this.akela.isLoner());
        assertNull(this.akela.getRank());
        assertEquals(4, this.pack.getMembers().size());
    }

    /** La reproduction ajoute des jeunes de rang γ (graine fixée) */
    @Test
    void reproductionAddsYoung() {
        this.pack.startReproduction(new Random(1));
        assertTrue(this.pack.getMembers().size() > 5);
        Werewolf young = this.pack.getMembers().get(5);
        assertEquals(AgeCategory.YOUNG, young.getAgeCategory());
        assertEquals(Rank.GAMMA, young.getRank());
    }

    /** Un membre répond au hurlement, l'émetteur ne se répond pas */
    @Test
    void membersAnswerBelongingHowl() {
        Howl howl = this.fenrir.howl(HowlType.BELONGING);
        Howl answer = this.luna.hear(howl);
        assertNotNull(answer);
        assertEquals(HowlType.BELONGING, answer.getType());
        assertNull(this.fenrir.hear(howl));
    }

    /** Un loup vieillit : jeune, adulte, puis vieux */
    @Test
    void werewolfAges() {
        Werewolf young = new Werewolf("Petit", Sex.MALE, 1, AgeCategory.YOUNG, 10, 0.1);
        young.age();
        assertEquals(AgeCategory.ADULT, young.getAgeCategory());
        young.age();
        assertEquals(AgeCategory.OLD, young.getAgeCategory());
    }

    /** Un mâle et une femelle solitaires fondent une meute */
    @Test
    void twoLonersFoundAPack() {
        Colony colony = new Colony(new Random(1));
        colony.addLoner(new Werewolf("A", Sex.MALE, 30, AgeCategory.ADULT, 50, 0.2));
        colony.addLoner(new Werewolf("B", Sex.FEMALE, 30, AgeCategory.ADULT, 50, 0.2));
        colony.createPackIfPossible();
        assertEquals(1, colony.getPacks().size());
        assertTrue(colony.getLoners().isEmpty());
    }

    /** La colonie tourne 20 tours sans erreur */
    @Test
    void colonyRunsWithoutError() {
        Colony colony = ColonySimulation.createColony(new Random(2));
        for (int i = 0; i < 20; i++) {
            colony.playOneTurn();
        }
        assertEquals(20, colony.getTurn());
    }

    @Test
    void alphaCoupleRebuiltAfterMaleLeaves() {
        this.pack.createHierarchy();
        this.fenrir.leavePack();
        assertNull(this.pack.getCouple());
        assertTrue(this.pack.reformAlphaCouple());
        assertSame(this.akela, this.pack.getCouple().getMale());
        assertEquals(Rank.ALPHA, this.akela.getRank());
        assertFalse(this.pack.reformAlphaCouple());
    }
}
