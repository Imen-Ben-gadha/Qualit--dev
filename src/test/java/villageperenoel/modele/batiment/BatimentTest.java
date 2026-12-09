package villageperenoel.modele.batiment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import villageperenoel.exception.BatimentException;
import villageperenoel.exception.BatimentPleinException;
import villageperenoel.exception.EntretienImpossibleException;
import villageperenoel.exception.PersonnageInterditException;
import villageperenoel.modele.enums.Nourriture;
import villageperenoel.modele.enums.Proprete;
import villageperenoel.modele.enums.Sexe;
import villageperenoel.modele.personnage.ElfePostier;
import villageperenoel.modele.personnage.EnfantVisiteur;
import villageperenoel.modele.personnage.FeeDeNoel;
import villageperenoel.modele.personnage.Lutin;
import villageperenoel.modele.personnage.Lycanthrope;
import villageperenoel.modele.personnage.Personnage;
import villageperenoel.modele.personnage.Renne;

/**
 * Tests des bâtiments du village
 */
class BatimentTest {

    @Test
    void chaletNonMixte() throws BatimentException {
        Chalet chalet = new Chalet("Chalet", 100, 3, Sexe.MALE);
        chalet.accueillir(new Lutin("Pépin", Sexe.MALE, 300));
        assertThrows(PersonnageInterditException.class,
                () -> chalet.accueillir(new FeeDeNoel("Aurore", Sexe.FEMELLE, 400)));
        assertThrows(PersonnageInterditException.class,
                () -> chalet.accueillir(new Renne("Tornade", Sexe.MALE, 10)));
    }

    @Test
    void batimentPleinRefuseLesPersonnages() throws BatimentException {
        Chalet chalet = new Chalet("Chalet", 100, 1, Sexe.MALE);
        chalet.accueillir(new Lutin("Pépin", Sexe.MALE, 300));
        assertThrows(BatimentPleinException.class,
                () -> chalet.accueillir(new Lutin("Grelot", Sexe.MALE, 100)));
    }

    @Test
    void personnageNePeutPasEntrerDeuxFois() throws BatimentException {
        Lutin lutin = new Lutin("Pépin", Sexe.MALE, 300);
        Chalet chalet = new Chalet("Chalet", 100, 3, Sexe.MALE);
        chalet.accueillir(lutin);
        assertThrows(BatimentException.class, () -> chalet.accueillir(lutin));
    }

    @Test
    void chaletFaitReposer() throws BatimentException {
        Lutin lutin = new Lutin("Pépin", Sexe.MALE, 300);
        Chalet chalet = new Chalet("Chalet", 100, 3, Sexe.MALE);
        chalet.accueillir(lutin);
        chalet.faireActivites();
        assertTrue(lutin.isEnRepos());
    }

    @Test
    void enclosAccepteUnSeulTypeDeCreature() throws BatimentException {
        Enclos enclos = new Enclos("Enclos", 100, 4, true);
        enclos.accueillir(new Renne("Tornade", Sexe.MALE, 10));
        enclos.accueillir(new Renne("Comète", Sexe.FEMELLE, 8));
        assertThrows(PersonnageInterditException.class,
                () -> enclos.accueillir(new Lycanthrope("Fenrir", Sexe.MALE, 40)));
        assertThrows(PersonnageInterditException.class,
                () -> enclos.accueillir(new Lutin("Pépin", Sexe.MALE, 300)));
    }

    @Test
    void atelierFaitTravaillerLesLutins() throws BatimentException {
        Atelier atelier = new Atelier("Atelier", 100, 4);
        Lutin lutin = new Lutin("Pépin", Sexe.MALE, 300);
        atelier.accueillir(lutin);
        assertThrows(PersonnageInterditException.class,
                () -> atelier.accueillir(new ElfePostier("Timbre", Sexe.MALE, 90)));
        atelier.faireActivites();
        assertTrue(lutin.isAuTravail());
        assertTrue(lutin.getMagie() > Personnage.MAGIE_DEPART);
    }

    @Test
    void bureauDePosteNAccepteQueLesElfesPostiers() throws BatimentException {
        BureauDePoste bureauDePoste = new BureauDePoste("Poste", 100, 4);
        bureauDePoste.accueillir(new ElfePostier("Timbre", Sexe.MALE, 90));
        assertThrows(PersonnageInterditException.class,
                () -> bureauDePoste.accueillir(new Lutin("Pépin", Sexe.MALE, 300)));
    }

    @Test
    void enfantSeDivertitPartout() throws BatimentException {
        Confiserie confiserie = new Confiserie("Confiserie", 100, 4, new Reserve("Réserve", 50, 10));
        EnfantVisiteur enfant = new EnfantVisiteur("Léa", Sexe.FEMELLE, 8);
        confiserie.accueillir(enfant);
        confiserie.faireActivites();
        assertTrue(enfant.getMagie() > Personnage.MAGIE_DEPART);
    }

    @Test
    void confiserieNourritAvecLaReserve() throws BatimentException {
        Reserve reserve = new Reserve("Réserve", 50, 10);
        reserve.ajouter(Nourriture.BISCUIT, 1);
        Confiserie confiserie = new Confiserie("Confiserie", 100, 4, reserve);
        Renne renne = new Renne("Tornade", Sexe.MALE, 10);
        renne.augmenterFaim(40);
        confiserie.accueillir(renne);
        confiserie.faireActivites();
        assertEquals(40 - Nourriture.BISCUIT.getValeurNutritive(), renne.getFaim());
        assertEquals(0, reserve.getQuantite(Nourriture.BISCUIT));
    }

    @Test
    void reserveEstLimiteeEtNAccueillePersonne() {
        Reserve reserve = new Reserve("Réserve", 50, 5);
        assertEquals(5, reserve.ajouter(Nourriture.BONBON, 8));
        assertEquals(Nourriture.BONBON, reserve.prendreNourriture());
        assertEquals(4, reserve.getQuantite(Nourriture.BONBON));
        assertThrows(PersonnageInterditException.class,
                () -> reserve.accueillir(new Lutin("Pépin", Sexe.MALE, 3)));
        assertThrows(EntretienImpossibleException.class, () -> reserve.entretenir());
    }

    @Test
    void entretienDemandeBatimentSaleEtVide() throws BatimentException {
        BoutiqueDeJouets boutique = new BoutiqueDeJouets("Boutique", 100, 4);
        assertThrows(EntretienImpossibleException.class, () -> boutique.entretenir());
        Lutin lutin = new Lutin("Pépin", Sexe.MALE, 300);
        boutique.accueillir(lutin);
        boutique.salir();
        boutique.salir();
        assertEquals(Proprete.MAUVAIS, boutique.getProprete());
        assertThrows(EntretienImpossibleException.class, () -> boutique.entretenir());
        boutique.retirer(lutin);
        boutique.entretenir();
        assertEquals(Proprete.BON, boutique.getProprete());
    }

    @Test
    void aireDeJeuxSeSalitPlusVite() {
        AireDeJeux aireDeJeux = new AireDeJeux("Aire", 100, 4);
        aireDeJeux.salir();
        assertEquals(Proprete.MAUVAIS, aireDeJeux.getProprete());
        assertFalse(aireDeJeux.estInterieur());
    }

    @Test
    void mortsRetiresAvecIterateur() throws BatimentException {
        EcoleDeMagie ecoleDeMagie = new EcoleDeMagie("École", 100, 4);
        Lutin lutin = new Lutin("Pépin", Sexe.MALE, 300);
        ecoleDeMagie.accueillir(lutin);
        ecoleDeMagie.accueillir(new Renne("Tornade", Sexe.MALE, 10));
        lutin.mourir();
        assertEquals(1, ecoleDeMagie.retirerMorts());
        assertFalse(ecoleDeMagie.contient(lutin));
        assertThrows(PersonnageInterditException.class, () -> ecoleDeMagie.accueillir(lutin));
    }

    @Test
    void stockEstGenerique() {
        Stock<String> stock = new Stock<String>(3);
        assertEquals(3, stock.ajouter("sapin", 5));
        assertTrue(stock.retirer("sapin"));
        assertFalse(stock.retirer("étoile"));
        assertEquals(2, stock.getQuantite("sapin"));
    }
}
