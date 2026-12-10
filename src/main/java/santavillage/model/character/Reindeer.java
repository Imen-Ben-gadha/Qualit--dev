package santavillage.model.character;

import santavillage.model.enums.Sex;

/**
 * Renne du traîneau du Père Noël : presque inoffensif
 */
public class Reindeer extends Creature {

    /**
     * Constructeur
     *
     * @param name   nom
     * @param sex sexe
     * @param age    âge
     */
    public Reindeer(String name, Sex sex, int age) {
        super(name, sex, age);
    }

    @Override
    public String getSound() {
        return "Brrrâme !";
    }

    /** 1 : le renne est herbivore, presque inoffensif */
    @Override
    public int getDangerLevel() {
        return 1;
    }
}
