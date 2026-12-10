package santavillage.controller;

import java.util.Random;

import santavillage.model.building.Building;
import santavillage.model.building.Reserve;
import santavillage.model.enums.Prank;
import santavillage.model.enums.Food;
import santavillage.model.character.Snowman;
import santavillage.model.character.Creature;
import santavillage.model.character.Humanoid;
import santavillage.model.character.Elf;
import santavillage.model.character.GameCharacter;
import santavillage.model.village.Village;

/**
 * Aspect temporel de la gestion du village du Père Noël
 * À chaque tour, des événements aléatoires arrivent puis la main est passée
 * au Père Noël (donc à l'utilisateur), avec un nombre d'actions limité
 */
public class Simulation {
    /** 3 actions : assez pour réagir, pas assez pour tout régler */
    public static final int ACTIONS_PER_TURN = 3;
    /** 24 tours, comme 24 heures avant la nuit de Noël : la partie finit forcément */
    public static final int MAX_TURNS = 24;
    /** Victoire à 80 % et défaite à 20 % de la magie maximale, autour du départ à 50 % */
    private static final int VICTORY_PERCENTAGE = 80;
    private static final int DEFEAT_PERCENTAGE = 20;

    /** Chances en % des événements de chaque tour : la faim est la plus fréquente */
    private static final int HUNGER_CHANCE = 50;
    private static final int TIREDNESS_CHANCE = 40;
    private static final int DIRT_CHANCE = 25;
    private static final int RESUPPLY_CHANCE = 50;
    private static final int SOUND_CHANCE = 20;
    private static final int PRANKSTER_CHANCE = 15;
    private static final int BEHAVE_CHANCE = 40;

    /** À 80 de faim ou de fatigue on perd 3 de magie ; une rencontre funèbre en fait perdre 25 (« drastiquement ») */
    private static final int EXHAUSTION_THRESHOLD = 80;
    private static final int EXHAUSTION_LOSS = 3;
    private static final int DEADLY_ENCOUNTER_LOSS = 25;

    private final Village village;
    private final Menu menu;
    private final Random random;
    private int turn;
    private final int victoryThreshold;
    private final int defeatThreshold;

    /**
     * Constructeur : les seuils dépendent du nombre de personnages au départ
     *
     * @param village village simulé
     * @param menu    menu du joueur
     * @param random  générateur de nombres aléatoires
     */
    public Simulation(Village village, Menu menu, Random random) {
        this.village = village;
        this.menu = menu;
        this.random = random;
        this.turn = 0;
        int maxMagic = village.getCharacterCount() * GameCharacter.MAX;
        this.victoryThreshold = maxMagic * VICTORY_PERCENTAGE / 100;
        this.defeatThreshold = maxMagic * DEFEAT_PERCENTAGE / 100;
    }

    /**
     * Lance la partie jusqu'à la victoire, la défaite ou l'abandon
     */
    public void start() {
        boolean running = true;
        while (running) {
            this.turn = this.turn + 1;
            System.out.println();
            System.out.println("========== Tour " + this.turn + "/" + MAX_TURNS + " ==========");
            this.playEvents();
            System.out.println("Magie de Noël totale : " + this.village.getTotalMagic()
                    + " (victoire à " + this.victoryThreshold + ", défaite à " + this.defeatThreshold + ")");
            if (this.isWon()) {
                System.out.println("VICTOIRE ! Le Père Noël part en tournée !");
                running = false;
            } else if (this.isLost()) {
                System.out.println("DÉFAITE... Pas assez de magie : Noël est annulé.");
                running = false;
            } else {
                running = this.menu.play(this.village, ACTIONS_PER_TURN);
            }
        }
    }

    /**
     * Tous les événements aléatoires d'un tour, puis les activités des bâtiments
     */
    public void playEvents() {
        this.starveAndTire();
        this.dirtyBuildings();
        this.fillReserves();
        this.makeNoise();
        this.handlePranksterElves();
        for (Building building : this.village.getBuildings()) {
            building.doActivities();
        }
        this.meltSnowmen();
        this.deadlyEncounters();
        for (Building building : this.village.getBuildings()) {
            building.removeDead();
        }
    }

    /**
     * @return vrai si la magie totale atteint le seuil de victoire
     */
    public boolean isWon() {
        return this.village.getTotalMagic() >= this.victoryThreshold;
    }

    /**
     * @return vrai si la magie est trop faible ou si la nuit de Noël est arrivée
     */
    public boolean isLost() {
        return this.village.getTotalMagic() <= this.defeatThreshold || this.turn >= MAX_TURNS;
    }

    /**
     * Tire au sort un événement
     *
     * @param percentage probabilité en %
     * @return vrai si l'événement a lieu
     */
    private boolean happens(int percentage) {
        return this.random.nextInt(100) < percentage;
    }

    /**
     * Modifie aléatoirement l'état de certains personnages (les affamer, les fatiguer)
     * Un personnage à bout perd de la magie
     */
    private void starveAndTire() {
        for (GameCharacter character : this.village.getCharacters()) {
            if (this.happens(HUNGER_CHANCE)) {
                character.increaseHunger(1 + this.random.nextInt(15));
            }
            if (!character.isResting() && this.happens(TIREDNESS_CHANCE)) {
                character.increaseTiredness(1 + this.random.nextInt(12));
            }
            if (character.getHunger() >= EXHAUSTION_THRESHOLD || character.getTiredness() >= EXHAUSTION_THRESHOLD) {
                character.decreaseMagic(EXHAUSTION_LOSS);
                System.out.println(character.getName() + " est à bout et perd de la magie.");
            }
        }
    }

    /**
     * Modifie aléatoirement l'état de propreté de certains bâtiments
     */
    private void dirtyBuildings() {
        for (Building building : this.village.getBuildings()) {
            if (this.happens(DIRT_CHANCE)) {
                building.dirty();
            }
        }
    }

    /**
     * Augmente aléatoirement les quantités de certaines nourritures dans les réserves
     */
    private void fillReserves() {
        Food[] foods = Food.values();
        for (Building building : this.village.getBuildings()) {
            if (building instanceof Reserve && this.happens(RESUPPLY_CHANCE)) {
                Reserve reserve = (Reserve) building;
                Food food = foods[this.random.nextInt(foods.length)];
                int added = reserve.add(food, 1 + this.random.nextInt(6));
                if (added > 0) {
                    System.out.println(reserve.getName() + " reçoit " + added + " " + food);
                }
            }
        }
    }

    /**
     * Génère aléatoirement l'émission de sons de certains personnages
     */
    private void makeNoise() {
        for (GameCharacter character : this.village.getCharacters()) {
            character.calmDown();
            if (this.happens(SOUND_CHANCE)) {
                character.makeSound();
            }
        }
    }

    /**
     * Des lutins deviennent farceurs, font des farces puis redeviennent sages
     */
    private void handlePranksterElves() {
        Prank[] pranks = Prank.values();
        for (Building building : this.village.getBuildings()) {
            for (GameCharacter character : building.getCharacters()) {
                if (character instanceof Elf) {
                    Elf elf = (Elf) character;
                    if (elf.isPrankster()) {
                        elf.playPrank(pranks[this.random.nextInt(pranks.length)], building.getCharacters());
                        if (this.happens(BEHAVE_CHANCE)) {
                            elf.behaveAgain();
                        }
                    } else if (this.happens(PRANKSTER_CHANCE)) {
                        elf.becomePrankster();
                        System.out.println(elf.getName() + " devient un lutin farceur !");
                    }
                }
            }
        }
    }

    /**
     * Les bonshommes de neige restés trop longtemps en intérieur fondent
     */
    private void meltSnowmen() {
        for (Building building : this.village.getBuildings()) {
            for (GameCharacter character : building.getCharacters()) {
                if (character instanceof Snowman) {
                    Snowman snowman = (Snowman) character;
                    if (snowman.passTurn(building.isIndoor())) {
                        System.out.println(snowman.getName() + " a fondu...");
                    }
                }
            }
        }
    }

    /**
     * Génère aléatoirement des rencontres funèbres : dans un même bâtiment,
     * une créature peut dévorer un humanoïde, surtout s'il se repose ou s'il est bruyant
     * Les autres humanoïdes présents perdent beaucoup de magie
     */
    private void deadlyEncounters() {
        for (Building building : this.village.getBuildings()) {
            for (GameCharacter predator : building.getCharacters()) {
                if (predator instanceof Creature && predator.isAlive()) {
                    Creature creature = (Creature) predator;
                    for (GameCharacter prey : building.getCharacters()) {
                        if (prey instanceof Humanoid && prey.isAlive()
                                && this.happens(devourChance(creature, prey))) {
                            prey.die();
                            System.out.println("RENCONTRE FUNÈBRE : " + creature.getName()
                                    + " dévore " + prey.getName() + " !");
                            this.shockWitnesses(building);
                        }
                    }
                }
            }
        }
    }

    /**
     * Les humanoïdes qui assistent à une rencontre funèbre perdent beaucoup de magie
     */
    private void shockWitnesses(Building building) {
        for (GameCharacter witness : building.getCharacters()) {
            if (witness instanceof Humanoid && witness.isAlive()) {
                witness.decreaseMagic(DEADLY_ENCOUNTER_LOSS);
            }
        }
    }

    /**
     * Chance (en %) qu'une créature dévore un humanoïde :
     * triplée s'il se repose, doublée s'il est bruyant
     *
     * @param creature créature
     * @param prey     humanoïde
     * @return la chance en pourcentage
     */
    public static int devourChance(Creature creature, GameCharacter prey) {
        int chance = creature.getDangerLevel();
        if (prey.isResting()) {
            chance = chance * 3;
        } else if (prey.isNoisy()) {
            chance = chance * 2;
        }
        return chance;
    }

    public int getTurn() { return this.turn; }
}
