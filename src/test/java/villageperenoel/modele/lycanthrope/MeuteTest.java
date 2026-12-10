package villageperenoel.modele.lycanthrope;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import villageperenoel.controleur.SimulationColonie;
import villageperenoel.modele.enums.CategorieAge;
import villageperenoel.modele.enums.Rang;
import villageperenoel.modele.enums.Sexe;
import villageperenoel.modele.enums.TypeHurlement;
import villageperenoel.modele.personnage.Lycanthrope;

/**
 * Tests du TD4 : lycanthropes, meute, couple α, hurlements et colonie
 */
class MeuteTest {
    private Meute meute;
    private Lycanthrope fenrir;
    private Lycanthrope luna;
    private Lycanthrope akela;
    private Lycanthrope grisou;
    private Lycanthrope raksha;

    /** Meute recréée avant chaque test, pour que les tests soient indépendants */
    @BeforeEach
    void creerMeute() {
        this.meute = new Meute("Meute test");
        this.fenrir = new Lycanthrope("Fenrir", Sexe.MALE, 40, CategorieAge.ADULTE, 80, 0.4);
        this.luna = new Lycanthrope("Luna", Sexe.FEMELLE, 35, CategorieAge.ADULTE, 70, 0.3);
        this.akela = new Lycanthrope("Akela", Sexe.MALE, 30, CategorieAge.ADULTE, 65, 0.6);
        this.grisou = new Lycanthrope("Grisou", Sexe.MALE, 25, CategorieAge.ADULTE, 20, 0.1);
        this.raksha = new Lycanthrope("Raksha", Sexe.FEMELLE, 28, CategorieAge.ADULTE, 55, 0.2);
        this.meute.ajouter(this.fenrir);
        this.meute.ajouter(this.luna);
        this.meute.ajouter(this.akela);
        this.meute.ajouter(this.grisou);
        this.meute.ajouter(this.raksha);
        this.meute.creerHierarchie();
    }

    /** Les plus forts de chaque sexe forment le couple α, les suivants sont β */
    @Test
    void hierarchieCommenceParLeCoupleAlpha() {
        assertSame(this.fenrir, this.meute.getCouple().getMale());
        assertSame(this.luna, this.meute.getCouple().getFemelle());
        assertEquals(Rang.ALPHA, this.fenrir.getRang());
        assertEquals(Rang.BETA, this.akela.getRang());
        assertEquals(Rang.BETA, this.raksha.getRang());
    }

    /** Grisou (force 20) est sous 60 % de la moyenne : il est ω */
    @Test
    void adulteFaibleEstOmega() {
        assertEquals(Rang.OMEGA, this.grisou.getRang());
    }

    /**
     * Fenrir (mâle α) a un niveau de 106 : Akela doit le dépasser pour le dominer
     */
    @Test
    void dominerMaleAlphaCreeNouveauCouple() {
        for (int i = 0; i < 10; i++) {
            this.akela.augmenterDomination();
        }
        assertTrue(this.akela.getNiveau() > this.fenrir.getNiveau());
        assertTrue(this.meute.tenterDomination(this.akela, this.fenrir));
        assertEquals(Rang.ALPHA, this.akela.getRang());
        assertEquals(Rang.BETA, this.fenrir.getRang());
        assertSame(this.akela, this.meute.getCouple().getMale());
    }

    /** Un α qui domine un inférieur garde son rang */
    @Test
    void alphaQuiDomineUnInferieurGardeSonRang() {
        assertTrue(this.meute.tenterDomination(this.fenrir, this.akela));
        assertEquals(Rang.ALPHA, this.fenrir.getRang());
        assertEquals(Rang.BETA, this.akela.getRang());
    }

    /** Une domination ratée fait baisser le facteur de domination */
    @Test
    void dominationRateeBaisseLeFacteur() {
        assertFalse(this.meute.tenterDomination(this.akela, this.fenrir));
        assertEquals(-1, this.akela.getFacteurDomination());
    }

    /** La femelle α ne peut pas être dominée */
    @Test
    void femelleAlphaNePeutPasEtreDominee() {
        assertFalse(this.meute.tenterDomination(this.raksha, this.luna));
        assertEquals(0, this.raksha.getFacteurDomination());
    }

    /** Sous -3 de domination, on perd un rang */
    @Test
    void facteurDominationBasFaitPerdreUnRang() {
        Lycanthrope autre = new Lycanthrope("Baloo", Sexe.MALE, 30, CategorieAge.ADULTE, 64, 0.2);
        this.meute.ajouter(autre);
        autre.setRang(Rang.BETA);
        for (int i = 0; i < 4; i++) {
            autre.diminuerDomination();
        }
        this.meute.decroitreRangs();
        assertEquals(Rang.GAMMA, autre.getRang());
    }

    /** Le dernier de son sexe à un rang le garde */
    @Test
    void dernierDeSonSexeGardeSonRang() {
        for (int i = 0; i < 4; i++) {
            this.raksha.diminuerDomination();
        }
        this.meute.decroitreRangs();
        assertEquals(Rang.BETA, this.raksha.getRang());
    }

    /** Quitter la meute rend solitaire et sans rang */
    @Test
    void quitterLaMeuteRendSolitaire() {
        this.akela.quitterMeute();
        assertTrue(this.akela.estSolitaire());
        assertNull(this.akela.getRang());
        assertEquals(4, this.meute.getMembres().size());
    }

    /** La reproduction ajoute des jeunes de rang γ (graine fixée) */
    @Test
    void reproductionAjouteDesJeunes() {
        this.meute.lancerReproduction(new Random(1));
        assertTrue(this.meute.getMembres().size() > 5);
        Lycanthrope jeune = this.meute.getMembres().get(5);
        assertEquals(CategorieAge.JEUNE, jeune.getCategorieAge());
        assertEquals(Rang.GAMMA, jeune.getRang());
    }

    /** Un membre répond au hurlement, l'émetteur ne se répond pas */
    @Test
    void membresRepondentAuHurlementDAppartenance() {
        Hurlement hurlement = this.fenrir.hurler(TypeHurlement.APPARTENANCE);
        Hurlement reponse = this.luna.entendre(hurlement);
        assertNotNull(reponse);
        assertEquals(TypeHurlement.APPARTENANCE, reponse.getType());
        assertNull(this.fenrir.entendre(hurlement));
    }

    /** Un loup vieillit : jeune, adulte, puis vieux */
    @Test
    void lycanthropeVieillit() {
        Lycanthrope jeune = new Lycanthrope("Petit", Sexe.MALE, 1, CategorieAge.JEUNE, 10, 0.1);
        jeune.vieillir();
        assertEquals(CategorieAge.ADULTE, jeune.getCategorieAge());
        jeune.vieillir();
        assertEquals(CategorieAge.VIEUX, jeune.getCategorieAge());
    }

    /** Un mâle et une femelle solitaires fondent une meute */
    @Test
    void deuxSolitairesFondentUneMeute() {
        Colonie colonie = new Colonie(new Random(1));
        colonie.ajouterSolitaire(new Lycanthrope("A", Sexe.MALE, 30, CategorieAge.ADULTE, 50, 0.2));
        colonie.ajouterSolitaire(new Lycanthrope("B", Sexe.FEMELLE, 30, CategorieAge.ADULTE, 50, 0.2));
        colonie.creerMeuteSiPossible();
        assertEquals(1, colonie.getMeutes().size());
        assertTrue(colonie.getSolitaires().isEmpty());
    }

    /** La colonie tourne 20 tours sans erreur */
    @Test
    void colonieTourneSansErreur() {
        Colonie colonie = SimulationColonie.creerColonie(new Random(2));
        for (int i = 0; i < 20; i++) {
            colonie.jouerUnTour();
        }
        assertEquals(20, colonie.getTour());
    }

    @Test
    void coupleAlphaReconstitueApresDepartDuMale() {
        this.meute.creerHierarchie();
        this.fenrir.quitterMeute();
        assertNull(this.meute.getCouple());
        assertTrue(this.meute.reformerCoupleAlpha());
        assertSame(this.akela, this.meute.getCouple().getMale());
        assertEquals(Rang.ALPHA, this.akela.getRang());
        assertFalse(this.meute.reformerCoupleAlpha());
    }
}
