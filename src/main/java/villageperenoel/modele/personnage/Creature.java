package villageperenoel.modele.personnage;

import villageperenoel.modele.enums.Sexe;

/**
 * Créature : renne, lycanthrope, bonhomme de neige ou esprit du Nord
 * Les créatures peuvent dévorer des humanoïdes lors d'une rencontre funèbre
 * Non scellée (non-sealed) : le renne, le lycanthrope, le bonhomme de neige et l'esprit peuvent en hériter librement
 */
public abstract non-sealed class Creature extends Personnage {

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
