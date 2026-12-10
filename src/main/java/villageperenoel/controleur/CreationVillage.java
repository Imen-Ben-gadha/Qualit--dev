package villageperenoel.controleur;

import villageperenoel.exception.BatimentException;
import villageperenoel.exception.VillageException;
import villageperenoel.modele.batiment.AireDeJeux;
import villageperenoel.modele.batiment.Atelier;
import villageperenoel.modele.batiment.Batiment;
import villageperenoel.modele.batiment.BoutiqueDeJouets;
import villageperenoel.modele.batiment.BureauDePoste;
import villageperenoel.modele.batiment.Chalet;
import villageperenoel.modele.batiment.Confiserie;
import villageperenoel.modele.batiment.EcoleDeMagie;
import villageperenoel.modele.batiment.Enclos;
import villageperenoel.modele.batiment.MaisonPereNoel;
import villageperenoel.modele.batiment.Reserve;
import villageperenoel.modele.batiment.TourHorloge;
import villageperenoel.modele.enums.Nourriture;
import villageperenoel.modele.enums.Sexe;
import villageperenoel.modele.enums.TypePersonnage;
import villageperenoel.modele.personnage.FabriquePersonnage;
import villageperenoel.modele.village.Village;

/**
 * Crée le village de départ de la partie, avec ses bâtiments et ses habitants
 */
public final class CreationVillage {
    /** 5000 m² : les bâtiments de départ en occupent 4000, il reste de la place */
    private static final double SUPERFICIE_MAX = 5000;
    /** 80 places : les bâtiments de départ en offrent 68 */
    private static final int CAPACITE_MAX = 80;
    /** 8 de chaque nourriture au départ, 30 au maximum (quantités limitées) */
    private static final int NOURRITURE_DEPART = 8;
    private static final int NOURRITURE_MAX = 30;

    /**
     * Constructeur privé : classe utilitaire, pas d'instance
     */
    private CreationVillage() {
    }

    /**
     * Crée le village avec ses bâtiments et ses habitants
     *
     * @return le village créé
     * @throws VillageException  si un bâtiment ne peut pas être construit
     * @throws BatimentException si un personnage ne peut pas être placé
     */
    public static Village creerVillage() throws VillageException, BatimentException {
        Village village = new Village("Village du Père Noël", SUPERFICIE_MAX, CAPACITE_MAX);

        Reserve reserve = new Reserve("Grande réserve", 200, NOURRITURE_MAX);
        for (Nourriture nourriture : Nourriture.values()) {
            reserve.ajouter(nourriture, NOURRITURE_DEPART);
        }
        Chalet chaletGarcons = new Chalet("Chalet des Sapins", 250, 6, Sexe.MALE);
        Chalet chaletFilles = new Chalet("Chalet des Flocons", 250, 6, Sexe.FEMELLE);
        Enclos enclosRennes = new Enclos("Enclos des rennes", 400, 6, true);
        Enclos enclosLoups = new Enclos("Enclos des loups", 300, 4, false);
        Enclos parcNeige = new Enclos("Parc enneigé", 300, 4, true);
        Enclos clairiere = new Enclos("Clairière boréale", 300, 4, true);
        Confiserie confiserie = new Confiserie("Confiserie", 150, 6, reserve);
        Atelier atelier = new Atelier("Atelier des jouets", 400, 8);
        BureauDePoste bureauDePoste = new BureauDePoste("Bureau de poste", 150, 4);
        EcoleDeMagie ecoleDeMagie = new EcoleDeMagie("École de magie", 300, 6);
        BoutiqueDeJouets boutique = new BoutiqueDeJouets("Boutique de jouets", 150, 6);
        AireDeJeux aireDeJeux = new AireDeJeux("Aire de jeux", 500, 8);

        village.construire(new MaisonPereNoel("Maison du Père Noël", 300));
        village.construire(new TourHorloge("Tour de l'horloge", 50));
        village.construire(reserve);
        village.construire(chaletGarcons);
        village.construire(chaletFilles);
        village.construire(enclosRennes);
        village.construire(enclosLoups);
        village.construire(parcNeige);
        village.construire(clairiere);
        village.construire(confiserie);
        village.construire(atelier);
        village.construire(bureauDePoste);
        village.construire(ecoleDeMagie);
        village.construire(boutique);
        village.construire(aireDeJeux);

        placer(atelier, TypePersonnage.LUTIN, "Pépin", Sexe.MALE, 312);
        placer(atelier, TypePersonnage.LUTIN, "Clochette", Sexe.FEMELLE, 205);
        placer(atelier, TypePersonnage.FEE_DE_NOEL, "Étincelle", Sexe.FEMELLE, 540);
        placer(chaletGarcons, TypePersonnage.LUTIN, "Grelot", Sexe.MALE, 150);
        placer(chaletFilles, TypePersonnage.FEE_DE_NOEL, "Aurore", Sexe.FEMELLE, 480);
        placer(bureauDePoste, TypePersonnage.ELFE_POSTIER, "Timbre", Sexe.MALE, 98);
        placer(bureauDePoste, TypePersonnage.ELFE_POSTIER, "Enveloppe", Sexe.FEMELLE, 120);
        placer(boutique, TypePersonnage.ENFANT_VISITEUR, "Léa", Sexe.FEMELLE, 8);
        placer(aireDeJeux, TypePersonnage.ENFANT_VISITEUR, "Tom", Sexe.MALE, 7);
        placer(enclosRennes, TypePersonnage.RENNE, "Tornade", Sexe.MALE, 12);
        placer(enclosRennes, TypePersonnage.RENNE, "Comète", Sexe.FEMELLE, 9);
        placer(enclosLoups, TypePersonnage.LYCANTHROPE, "Fenrir", Sexe.MALE, 40);
        placer(parcNeige, TypePersonnage.BONHOMME_DE_NEIGE, "Flocon", Sexe.MALE, 1);
        placer(clairiere, TypePersonnage.ESPRIT_DU_NORD, "Borée", Sexe.FEMELLE, 1000);
        return village;
    }

    /**
     * Crée un personnage avec la fabrique et le place dans un bâtiment
     */
    private static void placer(Batiment batiment, TypePersonnage type, String nom, Sexe sexe, int age)
            throws BatimentException {
        batiment.accueillir(FabriquePersonnage.creer(type, nom, sexe, age));
    }
}
