package villageperenoel.modele.village;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

import villageperenoel.exception.BatimentException;
import villageperenoel.exception.PersonnageInterditException;
import villageperenoel.exception.VillageException;
import villageperenoel.modele.batiment.Atelier;
import villageperenoel.modele.batiment.Chalet;
import villageperenoel.modele.batiment.MaisonPereNoel;
import villageperenoel.modele.batiment.TourHorloge;
import villageperenoel.modele.enums.Sexe;
import villageperenoel.modele.personnage.ComparateurMagie;
import villageperenoel.modele.personnage.FeeDeNoel;
import villageperenoel.modele.personnage.Lutin;
import villageperenoel.modele.personnage.Personnage;
import villageperenoel.outils.Tri;

/**
 * Tests du village, du Père Noël, de l'horloge et du tri
 */
class VillageTest {

    /** Singleton : il n'y a qu'un seul Père Noël */
    @Test
    void ilNYAQuUnSeulPereNoel() {
        assertSame(PereNoel.getInstance(), PereNoel.getInstance());
        assertSame(PereNoel.getInstance(), new Village("V", 100, 10).getPereNoel());
    }

    /** On ne peut pas construire deux maisons du Père Noël */
    @Test
    void maisonPereNoelEstUnique() throws VillageException {
        Village village = new Village("V", 1000, 10);
        village.construire(new MaisonPereNoel("Maison", 100));
        assertThrows(VillageException.class, () -> village.construire(new MaisonPereNoel("Autre", 100)));
    }

    /** Le village refuse un bâtiment trop grand ou trop de places */
    @Test
    void superficieEtCapaciteSontLimitees() throws VillageException {
        Village village = new Village("V", 300, 5);
        village.construire(new Atelier("A1", 200, 4));
        assertThrows(VillageException.class, () -> village.construire(new Atelier("A2", 200, 1)));
        assertThrows(VillageException.class, () -> village.construire(new Atelier("A3", 50, 2)));
    }

    /** La tour de l'horloge additionne la magie des personnages */
    @Test
    void tourHorlogeCompteLaMagie() throws VillageException, BatimentException {
        Village village = new Village("V", 1000, 10);
        village.construire(new TourHorloge("Tour", 10));
        Atelier atelier = new Atelier("Atelier", 100, 4);
        village.construire(atelier);
        Lutin lutin = new Lutin("Pépin", Sexe.MALE, 300);
        atelier.accueillir(lutin);
        atelier.accueillir(new FeeDeNoel("Aurore", Sexe.FEMELLE, 400));
        assertEquals(2, village.getNombrePersonnages());
        assertEquals(2 * Personnage.MAGIE_DEPART, village.getMagieTotale());
        assertSame(atelier, village.trouverBatiment(lutin));
    }

    /** Un transfert refusé laisse le personnage à sa place */
    @Test
    void transfertRefuseGardeLePersonnageEnPlace() throws BatimentException {
        Atelier atelier = new Atelier("Atelier", 100, 4);
        Chalet chalet = new Chalet("Chalet", 100, 4, Sexe.MALE);
        FeeDeNoel fee = new FeeDeNoel("Aurore", Sexe.FEMELLE, 400);
        atelier.accueillir(fee);
        assertThrows(PersonnageInterditException.class,
                () -> PereNoel.getInstance().transferer(fee, atelier, chalet));
        assertTrue(atelier.contient(fee));
    }

    /** Un transfert réussi déplace le personnage */
    @Test
    void transfertDeplaceLePersonnage() throws BatimentException {
        Atelier atelier = new Atelier("Atelier", 100, 4);
        Chalet chalet = new Chalet("Chalet", 100, 4, Sexe.MALE);
        Lutin lutin = new Lutin("Pépin", Sexe.MALE, 300);
        atelier.accueillir(lutin);
        PereNoel.getInstance().transferer(lutin, atelier, chalet);
        assertTrue(chalet.contient(lutin));
        assertTrue(atelier.estVide());
        assertThrows(BatimentException.class, () -> PereNoel.getInstance().transferer(lutin, atelier, chalet));
    }

    /** Le tri par insertion range les personnages par magie croissante */
    @Test
    void triParInsertionClasseParMagie() {
        Lutin a = new Lutin("A", Sexe.MALE, 1);
        Lutin b = new Lutin("B", Sexe.MALE, 1);
        Lutin c = new Lutin("C", Sexe.MALE, 1);
        a.augmenterMagie(30);
        c.diminuerMagie(30);
        ArrayList<Personnage> liste = new ArrayList<Personnage>();
        liste.add(a);
        liste.add(b);
        liste.add(c);
        Tri.triParInsertion(liste, new ComparateurMagie());
        assertSame(c, liste.get(0));
        assertSame(b, liste.get(1));
        assertSame(a, liste.get(2));
    }

    /** L'horloge commence à 8h00 et avance de 10 minutes */
    @Test
    void horlogeAvance() {
        Horloge horloge = new Horloge();
        assertEquals("8h00", horloge.getHeure());
        horloge.avancer();
        assertEquals("8h10", horloge.getHeure());
        horloge.arreter();
        assertTrue(!horloge.isEnMarche());
    }
}
