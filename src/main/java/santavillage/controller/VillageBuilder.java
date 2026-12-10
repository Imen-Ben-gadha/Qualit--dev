package santavillage.controller;

import santavillage.exception.BuildingException;
import santavillage.exception.VillageException;
import santavillage.model.building.Playground;
import santavillage.model.building.Workshop;
import santavillage.model.building.Building;
import santavillage.model.building.ToyShop;
import santavillage.model.building.PostOffice;
import santavillage.model.building.Chalet;
import santavillage.model.building.CandyShop;
import santavillage.model.building.MagicSchool;
import santavillage.model.building.Enclosure;
import santavillage.model.building.SantaHouse;
import santavillage.model.building.Reserve;
import santavillage.model.building.ClockTower;
import santavillage.model.enums.Food;
import santavillage.model.enums.Sex;
import santavillage.model.enums.CharacterType;
import santavillage.model.character.CharacterFactory;
import santavillage.model.village.Village;

/**
 * Crée le village de départ de la partie, avec ses bâtiments et ses habitants
 */
public final class VillageBuilder {
    /** 5000 m² : les bâtiments de départ en occupent 4000, il reste de la place */
    private static final double MAX_AREA = 5000;
    /** 80 places : les bâtiments de départ en offrent 68 */
    private static final int MAX_CAPACITY = 80;
    /** 8 de chaque nourriture au départ, 30 au maximum (quantités limitées) */
    private static final int STARTING_FOOD = 8;
    private static final int MAX_FOOD = 30;

    /**
     * Constructeur privé : classe utilitaire, pas d'instance
     */
    private VillageBuilder() {
    }

    /**
     * Crée le village avec ses bâtiments et ses habitants
     *
     * @return le village créé
     * @throws VillageException  si un bâtiment ne peut pas être construit
     * @throws BuildingException si un personnage ne peut pas être placé
     */
    public static Village createVillage() throws VillageException, BuildingException {
        Village village = new Village("Village du Père Noël", MAX_AREA, MAX_CAPACITY);

        Reserve reserve = new Reserve("Grande réserve", 200, MAX_FOOD);
        for (Food food : Food.values()) {
            reserve.add(food, STARTING_FOOD);
        }
        Chalet boysChalet = new Chalet("Chalet des Sapins", 250, 6, Sex.MALE);
        Chalet girlsChalet = new Chalet("Chalet des Flocons", 250, 6, Sex.FEMALE);
        Enclosure reindeerEnclosure = new Enclosure("Enclos des rennes", 400, 6, true);
        Enclosure wolfEnclosure = new Enclosure("Enclos des loups", 300, 4, false);
        Enclosure snowPark = new Enclosure("Parc enneigé", 300, 4, true);
        Enclosure clearing = new Enclosure("Clairière boréale", 300, 4, true);
        CandyShop candyShop = new CandyShop("Confiserie", 150, 6, reserve);
        Workshop workshop = new Workshop("Atelier des jouets", 400, 8);
        PostOffice postOffice = new PostOffice("Bureau de poste", 150, 4);
        MagicSchool magicSchool = new MagicSchool("École de magie", 300, 6);
        ToyShop shop = new ToyShop("Boutique de jouets", 150, 6);
        Playground playground = new Playground("Aire de jeux", 500, 8);

        village.build(new SantaHouse("Maison du Père Noël", 300));
        village.build(new ClockTower("Tour de l'horloge", 50));
        village.build(reserve);
        village.build(boysChalet);
        village.build(girlsChalet);
        village.build(reindeerEnclosure);
        village.build(wolfEnclosure);
        village.build(snowPark);
        village.build(clearing);
        village.build(candyShop);
        village.build(workshop);
        village.build(postOffice);
        village.build(magicSchool);
        village.build(shop);
        village.build(playground);

        place(workshop, CharacterType.ELF, "Pépin", Sex.MALE, 312);
        place(workshop, CharacterType.ELF, "Clochette", Sex.FEMALE, 205);
        place(workshop, CharacterType.CHRISTMAS_FAIRY, "Étincelle", Sex.FEMALE, 540);
        place(boysChalet, CharacterType.ELF, "Grelot", Sex.MALE, 150);
        place(girlsChalet, CharacterType.CHRISTMAS_FAIRY, "Aurore", Sex.FEMALE, 480);
        place(postOffice, CharacterType.POSTAL_ELF, "Timbre", Sex.MALE, 98);
        place(postOffice, CharacterType.POSTAL_ELF, "Enveloppe", Sex.FEMALE, 120);
        place(shop, CharacterType.VISITING_CHILD, "Léa", Sex.FEMALE, 8);
        place(playground, CharacterType.VISITING_CHILD, "Tom", Sex.MALE, 7);
        place(reindeerEnclosure, CharacterType.REINDEER, "Tornade", Sex.MALE, 12);
        place(reindeerEnclosure, CharacterType.REINDEER, "Comète", Sex.FEMALE, 9);
        place(wolfEnclosure, CharacterType.WEREWOLF, "Fenrir", Sex.MALE, 40);
        place(snowPark, CharacterType.SNOWMAN, "Flocon", Sex.MALE, 1);
        place(clearing, CharacterType.NORTHERN_SPIRIT, "Borée", Sex.FEMALE, 1000);
        return village;
    }

    /**
     * Crée un personnage avec la fabrique et le place dans un bâtiment
     */
    private static void place(Building building, CharacterType type, String name, Sex sex, int age)
            throws BuildingException {
        building.welcome(CharacterFactory.create(type, name, sex, age));
    }
}
