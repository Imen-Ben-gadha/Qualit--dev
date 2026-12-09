package villageperenoel.modele.personnage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

import villageperenoel.modele.enums.Farce;
import villageperenoel.modele.enums.Nourriture;
import villageperenoel.modele.enums.Sexe;
import villageperenoel.modele.enums.TypePersonnage;

/**
 * Tests des personnages du village
 */
class PersonnageTest {

    @Test
    void nouveauPersonnageALaMagieDeDepart() {
        Personnage lutin = new Lutin("Pépin", Sexe.MALE, 300);
        assertEquals(Personnage.MAGIE_DEPART, lutin.getMagie());
        assertEquals(0, lutin.getFaim());
        assertTrue(lutin.isVivant());
    }

    @Test
    void magieResteEntreZeroEtMax() {
        Personnage renne = new Renne("Tornade", Sexe.MALE, 10);
        renne.augmenterMagie(500);
        assertEquals(Personnage.MAX, renne.getMagie());
        renne.diminuerMagie(500);
        assertEquals(0, renne.getMagie());
    }

    @Test
    void nePeutPasMangerEnSeReposant() {
        Personnage elfePostier = new ElfePostier("Timbre", Sexe.MALE, 90);
        elfePostier.augmenterFaim(30);
        elfePostier.seReposer();
        assertFalse(elfePostier.seRestaurer(Nourriture.GRUAU_AVOINE));
        elfePostier.seMettreEnActivite();
        assertTrue(elfePostier.seRestaurer(Nourriture.GRUAU_AVOINE));
        assertEquals(5, elfePostier.getFaim());
    }

    @Test
    void travaillerAugmenteLaMagie() {
        ElfePostier elfePostier = new ElfePostier("Timbre", Sexe.MALE, 90);
        elfePostier.travailler();
        assertEquals(Personnage.MAGIE_DEPART + Personnage.GAIN_ACTIVITE, elfePostier.getMagie());
        assertTrue(elfePostier.isAuTravail());
    }

    @Test
    void magieEnfantCompteDouble() {
        EnfantVisiteur enfant = new EnfantVisiteur("Léa", Sexe.FEMELLE, 8);
        enfant.seDivertir();
        assertEquals(Personnage.MAGIE_DEPART + 2 * Personnage.GAIN_ACTIVITE, enfant.getMagie());
    }

    @Test
    void emettreUnSonRendBruyant() {
        Personnage fee = new FeeDeNoel("Aurore", Sexe.FEMELLE, 480);
        fee.emettreSon();
        assertTrue(fee.isBruyant());
        fee.calmer();
        assertFalse(fee.isBruyant());
    }

    @Test
    void bonhommeFondEnInterieur() {
        BonhommeDeNeige bonhomme = new BonhommeDeNeige("Flocon", Sexe.MALE, 1);
        for (int i = 0; i < BonhommeDeNeige.TOURS_MAX_INTERIEUR; i++) {
            assertFalse(bonhomme.passerUnTour(true));
        }
        assertTrue(bonhomme.passerUnTour(true));
        assertFalse(bonhomme.isVivant());
    }

    @Test
    void bonhommeNeFondPasDehors() {
        BonhommeDeNeige bonhomme = new BonhommeDeNeige("Flocon", Sexe.MALE, 1);
        for (int i = 0; i < 10; i++) {
            assertFalse(bonhomme.passerUnTour(false));
        }
        assertEquals(0, bonhomme.getToursEnInterieur());
    }

    @Test
    void farceAideLesHumanoidesEtGeneLesCreatures() {
        Lutin lutin = new Lutin("Pépin", Sexe.MALE, 300);
        EnfantVisiteur enfant = new EnfantVisiteur("Léa", Sexe.FEMELLE, 8);
        Renne renne = new Renne("Tornade", Sexe.MALE, 10);
        ArrayList<Personnage> temoins = new ArrayList<Personnage>();
        temoins.add(lutin);
        temoins.add(enfant);
        temoins.add(renne);
        lutin.devenirFarceur();
        lutin.faireFarce(Farce.LAIT_MAGIQUE, temoins);
        assertEquals(Personnage.MAGIE_DEPART + 2 * Lutin.EFFET_FARCE, enfant.getMagie());
        assertEquals(Personnage.MAGIE_DEPART - Lutin.EFFET_FARCE, renne.getMagie());
        assertEquals(Personnage.MAGIE_DEPART, lutin.getMagie());
    }

    @Test
    void fabriqueCreeLeBonType() {
        assertTrue(FabriquePersonnage.creer(TypePersonnage.LYCANTHROPE, "Fenrir", Sexe.MALE, 40) instanceof Lycanthrope);
        assertTrue(FabriquePersonnage.creer(TypePersonnage.LUTIN, "Pépin", Sexe.MALE, 3) instanceof Lutin);
        assertTrue(FabriquePersonnage.creer(TypePersonnage.ESPRIT_DU_NORD, "Borée", Sexe.FEMELLE, 9)
                instanceof EspritDuNord);
    }
}
