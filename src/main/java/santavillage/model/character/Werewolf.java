package santavillage.model.character;

import java.util.Random;

import santavillage.model.enums.AgeCategory;
import santavillage.model.enums.Rank;
import santavillage.model.enums.Sex;
import santavillage.model.enums.HowlType;
import santavillage.model.werewolf.Howl;
import santavillage.model.werewolf.Pack;

/**
 * Lycanthrope (loup-garou)
 * TD3 : créature du village, la plus dangereuse
 * TD4 : il possède une catégorie d'âge, une force, un facteur de domination,
 * un rang, un niveau, un facteur d'impétuosité et une meute (ou il est solitaire)
 */
public class Werewolf extends Creature implements FantasticBeing {
    /** 50 : force moyenne pour le lycanthrope du village (le TD3 n'utilise pas la force) */
    private static final int DEFAULT_STRENGTH = 50;
    /** 0,3 : caractère plutôt calme (l'impétuosité va de 0 à 1) */
    private static final double DEFAULT_IMPETUOSITY = 0.3;
    /** 5 % : même le meilleur loup garde un petit risque de quitter la colonie */
    private static final int MIN_LEAVING_CHANCE = 5;

    private AgeCategory ageCategory;
    private final int strength;
    private int dominationFactor;
    private Rank rank;
    private final double impetuosity;
    private Pack pack;

    /**
     * Constructeur d'un lycanthrope adulte de force moyenne (utilisé par le village)
     *
     * @param name   nom
     * @param sex sexe
     * @param age    âge
     */
    public Werewolf(String name, Sex sex, int age) {
        this(name, sex, age, AgeCategory.ADULT, DEFAULT_STRENGTH, DEFAULT_IMPETUOSITY);
    }

    /**
     * Constructeur complet : le lycanthrope est solitaire (sans meute ni rang)
     *
     * @param name        nom
     * @param sex      sexe
     * @param age         âge
     * @param ageCategory jeune, adulte ou vieux
     * @param strength    force
     * @param impetuosity facteur d'impétuosité entre 0 et 1
     */
    public Werewolf(String name, Sex sex, int age, AgeCategory ageCategory, int strength, double impetuosity) {
        super(name, sex, age);
        this.ageCategory = ageCategory;
        this.strength = strength;
        this.impetuosity = impetuosity;
        this.dominationFactor = 0;
        this.rank = null;
        this.pack = null;
    }

    @Override
    public String getSound() {
        return "Aouuuuuh !";
    }

    /** 5 : le plus dangereux, le sujet dit « en particulier par les lycanthropes » */
    @Override
    public int getDangerLevel() {
        return 5;
    }

    @Override
    public void behaveAsFantasticBeing() {
        this.doOwnActivity();
        System.out.println(this.getName() + " hurle à la lune.");
    }

    /**
     * Niveau : critère de qualité subjectif d'un lycanthrope, calculé
     * en fonction de la catégorie d'âge, de la force, du facteur de domination et du rang
     * La domination compte double car c'est une victoire prouvée ; un adulte gagne 10, un vieux 5
     *
     * @return le niveau
     */
    public int getLevel() {
        int level = this.strength + 2 * this.dominationFactor;
        if (this.ageCategory == AgeCategory.ADULT) {
            level = level + 10;
        } else if (this.ageCategory == AgeCategory.OLD) {
            level = level + 5;
        }
        if (this.rank != null) {
            level = level + 2 * (Rank.OMEGA.ordinal() - this.rank.ordinal());
        }
        return level;
    }

    /**
     * Affiche les caractéristiques du lycanthrope
     */
    public void display() {
        System.out.println(this);
    }

    /**
     * Le lycanthrope hurle
     *
     * @param type type de hurlement
     * @return le hurlement émis
     */
    public Howl howl(HowlType type) {
        Howl howl = new Howl(this, type);
        System.out.println("  " + howl);
        return howl;
    }

    /**
     * Le lycanthrope entend un hurlement, s'il en est capable
     * Il répond à un hurlement d'appartenance par son propre hurlement
     * d'appartenance (cette réponse n'appelle pas d'autre réponse)
     *
     * @param howl hurlement entendu
     * @return la réponse, ou null s'il ne répond pas
     */
    public Howl hear(Howl howl) {
        if (!this.canHear() || howl.getEmitter() == this) {
            return null;
        }
        if (howl.getType() == HowlType.BELONGING && this.pack != null) {
            return this.howl(HowlType.BELONGING);
        }
        return null;
    }

    /**
     * @return vrai si le lycanthrope est en capacité d'entendre (il est vivant)
     */
    public boolean canHear() {
        return this.isAlive();
    }

    /**
     * Le lycanthrope se sépare de sa meute et devient solitaire
     */
    public void leavePack() {
        if (this.pack != null) {
            this.pack.remove(this);
        }
    }

    /**
     * Le lycanthrope se transforme en humain. En fonction de son niveau, il peut
     * quitter sa meute pour toujours (équivalent à sa mort) :
     * plus son niveau est faible, plus il risque de partir
     *
     * @param random générateur aléatoire
     * @return vrai s'il a quitté la colonie
     */
    public boolean turnIntoHuman(Random random) {
        System.out.println(this.getName() + " se transforme en humain...");
        int leavingChance = Math.max(MIN_LEAVING_CHANCE, 50 - this.getLevel() / 2);
        if (random.nextInt(100) < leavingChance) {
            this.leavePack();
            this.die();
            System.out.println("  ... et quitte définitivement la colonie.");
            return true;
        }
        System.out.println("  ... puis redevient un loup.");
        return false;
    }

    /**
     * Fait passer le lycanthrope à la catégorie d'âge suivante
     */
    public void age() {
        if (this.ageCategory == AgeCategory.YOUNG) {
            this.ageCategory = AgeCategory.ADULT;
        } else if (this.ageCategory == AgeCategory.ADULT) {
            this.ageCategory = AgeCategory.OLD;
        }
    }

    /**
     * Augmente le facteur de domination (domination réussie)
     */
    public void increaseDomination() {
        this.dominationFactor = this.dominationFactor + 1;
    }

    /**
     * Diminue le facteur de domination (soumission ou agression subie)
     */
    public void decreaseDomination() {
        this.dominationFactor = this.dominationFactor - 1;
    }

    /**
     * Remet le facteur de domination à zéro (après une perte de rang)
     */
    public void resetDomination() {
        this.dominationFactor = 0;
    }

    /**
     * @return vrai si le lycanthrope n'a pas de meute
     */
    public boolean isLoner() {
        return this.pack == null;
    }

    public AgeCategory getAgeCategory() { return this.ageCategory; }
    public int getStrength() { return this.strength; }
    public int getDominationFactor() { return this.dominationFactor; }
    public Rank getRank() { return this.rank; }
    public double getImpetuosity() { return this.impetuosity; }
    public Pack getPack() { return this.pack; }

    public void setRank(Rank rank) { this.rank = rank; }
    public void setPack(Pack pack) { this.pack = pack; }

    @Override
    public String toString() {
        String belonging = "solitaire";
        if (this.pack != null) {
            belonging = this.pack.getName();
        }
        return this.getName() + " (" + this.getSex() + ", " + this.ageCategory + ") rang=" + this.rank
                + " force=" + this.strength + " domination=" + this.dominationFactor
                + " niveau=" + this.getLevel() + " [" + belonging + "]";
    }
}
