/**
 * Renne du traîneau du Père Noël : presque inoffensif
 */
package villageperenoel.modele.personnage;

import villageperenoel.modele.enums.Sexe;

public final class Renne extends Creature {

    /**
     * Constructeur
     *
     * @param nom   nom
     * @param sexe sexe
     * @param age    âge
     */
    public Renne(String nom, Sexe sexe, int age) {
        super(nom, sexe, age);
    }

    @Override
    public String getSon() {
        return "Brrrâme !";
    }

    @Override
    public int getDangerosite() {
        return 1;
    }
}