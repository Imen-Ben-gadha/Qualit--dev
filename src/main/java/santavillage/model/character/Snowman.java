package santavillage.model.character;

import santavillage.model.enums.Sex;

/**
 * Bonhomme de neige vivant : il fond s'il reste trop longtemps en intérieur
 */
public class Snowman extends Creature implements FantasticBeing {
    /** 3 tours : le joueur a le temps de le ressortir avant qu'il fonde */
    public static final int MAX_INDOOR_TURNS = 3;

    private int indoorTurns;

    /**
     * Constructeur
     *
     * @param name   nom
     * @param sex sexe
     * @param age    âge
     */
    public Snowman(String name, Sex sex, int age) {
        super(name, sex, age);
        this.indoorTurns = 0;
    }

    @Override
    public String getSound() {
        return "Crrrouch !";
    }

    /** 2 : peu dangereux, mais plus qu'un renne car c'est une créature magique */
    @Override
    public int getDangerLevel() {
        return 2;
    }

    @Override
    public void behaveAsFantasticBeing() {
        this.doOwnActivity();
        System.out.println(this.getName() + " fait tourbillonner la neige.");
    }

    /**
     * Fait passer un tour au bonhomme de neige
     *
     * @param indoors vrai s'il est dans un bâtiment fermé
     * @return vrai s'il vient de fondre
     */
    public boolean passTurn(boolean indoors) {
        if (indoors) {
            this.indoorTurns = this.indoorTurns + 1;
        } else {
            this.indoorTurns = 0;
        }
        if (this.isAlive() && this.indoorTurns > MAX_INDOOR_TURNS) {
            this.die();
            return true;
        }
        return false;
    }

    public int getIndoorTurns() { return this.indoorTurns; }
}
