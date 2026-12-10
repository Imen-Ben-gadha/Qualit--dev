package santavillage.model.character;

import santavillage.model.enums.Sex;

/**
 * Créature : renne, lycanthrope, bonhomme de neige ou esprit du Nord
 * Les créatures peuvent dévorer des humanoïdes lors d'une rencontre funèbre
 * Non scellée (non-sealed) : le renne, le lycanthrope, le bonhomme de neige et l'esprit peuvent en hériter librement
 */
public abstract non-sealed class Creature extends GameCharacter {

    /**
     * Constructeur
     *
     * @param name   nom
     * @param sex sexe
     * @param age    âge
     */
    public Creature(String name, Sex sex, int age) {
        super(name, sex, age);
    }

    /**
     * Dangerosité de la créature lors d'une rencontre funèbre
     *
     * @return la dangerosité (plus elle est grande, plus la créature dévore)
     */
    public abstract int getDangerLevel();
}
