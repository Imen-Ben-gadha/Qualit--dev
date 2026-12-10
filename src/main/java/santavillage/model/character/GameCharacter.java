package santavillage.model.character;

import santavillage.model.enums.Food;
import santavillage.model.enums.Sex;

/**
 * Personnage du village du Père Noël
 * Classe abstraite : un personnage est soit un humanoïde, soit une créature
 * Scellée (sealed) : seules Humanoid et Creature ont le droit d'en hériter, comme le veut le sujet
 *
 * Invariant : la faim, la fatigue et la magie sont toujours entre 0 et MAX
 */
public abstract sealed class GameCharacter permits Humanoid, Creature {
    /** Échelle de 0 à 100 : les indicateurs se lisent comme des pourcentages */
    public static final int MAX = 100;
    /** 50 : à égale distance de la victoire (80 %) et de la défaite (20 %) */
    public static final int STARTING_MAGIC = 50;
    /** 5 : il faut une dizaine d'activités pour atteindre le maximum */
    public static final int ACTIVITY_GAIN = 5;
    /** 20 : un repos compense la fatigue de 4 activités */
    private static final int REST_RECOVERY = 20;
    /** 5 : une activité fatigue autant qu'elle rapporte de magie */
    private static final int ACTIVITY_TIREDNESS = 5;

    private final String name;
    private final Sex sex;
    private final int age;

    private int hunger;
    private int tiredness;
    private int magic;

    private boolean resting;
    private boolean atWork;
    private boolean noisy;
    private boolean alive;

    /**
     * Constructeur : le personnage est rassasié, reposé et vivant
     *
     * @param name   nom du personnage
     * @param sex sexe du personnage
     * @param age    âge du personnage
     */
    public GameCharacter(String name, Sex sex, int age) {
        this.name = name;
        this.sex = sex;
        this.age = age;
        this.hunger = 0;
        this.tiredness = 0;
        this.magic = STARTING_MAGIC;
        this.resting = false;
        this.atWork = false;
        this.noisy = false;
        this.alive = true;
    }

    /**
     * Son propre à chaque type de personnage (méthode abstraite)
     *
     * @return le son du personnage
     */
    public abstract String getSound();

    /**
     * Le personnage émet un son : il devient bruyant
     */
    public void makeSound() {
        this.noisy = true;
        System.out.println(this.name + " : " + this.getSound());
    }

    /**
     * Le personnage n'est plus bruyant
     */
    public void calmDown() {
        this.noisy = false;
    }

    /**
     * Le personnage se déplace vers un lieu
     *
     * @param place nom du lieu
     */
    public void moveTo(String place) {
        this.startActivity();
        System.out.println(this.name + " se rend à " + place + ".");
    }

    /**
     * Le personnage se restaure, seulement s'il ne se repose pas
     *
     * @param food nourriture mangée
     * @return vrai si le personnage a mangé, faux sinon
     */
    public boolean eat(Food food) {
        if (this.resting) {
            return false;
        }
        this.hunger = Math.max(0, this.hunger - food.getNutritionalValue());
        return true;
    }

    /**
     * Le personnage se repose : sa fatigue baisse
     */
    public void rest() {
        this.resting = true;
        this.atWork = false;
        this.tiredness = Math.max(0, this.tiredness - REST_RECOVERY);
    }

    /**
     * Le personnage se met en activité (il ne se repose plus)
     */
    public void startActivity() {
        this.resting = false;
        this.atWork = false;
    }

    /**
     * Activité propre au personnage (travailler, se divertir, etc.)
     * Elle fatigue un peu et augmente la magie de Noël
     */
    protected void doOwnActivity() {
        this.startActivity();
        this.increaseTiredness(ACTIVITY_TIREDNESS);
        this.increaseMagic(ACTIVITY_GAIN);
    }

    /**
     * Augmente la magie de Noël (sans dépasser MAX)
     * Précondition : valeur >= 0
     *
     * @param value quantité ajoutée
     */
    public void increaseMagic(int value) {
        this.magic = Math.min(MAX, this.magic + value);
    }

    /**
     * Diminue la magie de Noël (sans descendre sous 0)
     * Précondition : valeur >= 0
     *
     * @param value quantité retirée
     */
    public void decreaseMagic(int value) {
        this.magic = Math.max(0, this.magic - value);
    }

    /**
     * Augmente la faim (sans dépasser MAX)
     *
     * @param value quantité ajoutée
     */
    public void increaseHunger(int value) {
        this.hunger = Math.min(MAX, this.hunger + value);
    }

    /**
     * Augmente la fatigue (sans dépasser MAX)
     *
     * @param value quantité ajoutée
     */
    public void increaseTiredness(int value) {
        this.tiredness = Math.min(MAX, this.tiredness + value);
    }

    /**
     * Le personnage meurt (dévoré, fondu, parti...)
     */
    public void die() {
        this.alive = false;
    }

    /**
     * @param atWork vrai si le personnage est en train de travailler
     */
    protected void setAtWork(boolean atWork) {
        this.atWork = atWork;
    }

    public String getName() { return this.name; }
    public Sex getSex() { return this.sex; }
    public int getAge() { return this.age; }
    public int getHunger() { return this.hunger; }
    public int getTiredness() { return this.tiredness; }
    public int getMagic() { return this.magic; }
    public boolean isResting() { return this.resting; }
    public boolean isAtWork() { return this.atWork; }
    public boolean isNoisy() { return this.noisy; }
    public boolean isAlive() { return this.alive; }

    @Override
    public String toString() {
        String text = this.name + " (" + this.getClass().getSimpleName() + ", " + this.sex + ", " + this.age
                + " ans) faim=" + this.hunger + " fatigue=" + this.tiredness + " magie=" + this.magic;
        if (this.resting) {
            text = text + " [repos]";
        }
        return text;
    }
}
