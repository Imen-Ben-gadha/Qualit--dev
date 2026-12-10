package santavillage.model.character;

import santavillage.model.enums.Sex;

/**
 * Humanoïde : lutin, elfe postier, fée de Noël ou enfant visiteur
 * Les humanoïdes peuvent être dévorés lors d'une rencontre funèbre
 * Non scellée (non-sealed) : le lutin, l'elfe, la fée et l'enfant peuvent en hériter librement
 */
public abstract non-sealed class Humanoid extends GameCharacter {

    /**
     * Constructeur
     *
     * @param name   nom
     * @param sex sexe
     * @param age    âge
     */
    public Humanoid(String name, Sex sex, int age) {
        super(name, sex, age);
    }
}
