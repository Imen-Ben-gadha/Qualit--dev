package villageperenoel.modele.personnage;

import villageperenoel.modele.enums.Sexe;

/**
 * Créature : renne, lycanthrope, bonhomme de neige ou esprit du Nord
 * Les créatures peuvent dévorer des humanoïdes lors d'une rencontre funèbre
 */
public abstract class Creature extends Personnage {

    /**
     * Constructeur
     *
     * @param nom   nom
     * @param sexe sexe
     * @param age    âge
     */
    public Creature(String nom, Sexe sexe, int age) {
        super(nom, sexe, age);
    }

    /**
     * Dangerosité de la créature lors d'une rencontre funèbre
     *
     * @return la dangerosité (plus elle est grande, plus la créature dévore)
     */
    public abstract int getDangerosite();
}
