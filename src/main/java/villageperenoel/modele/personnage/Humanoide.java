package villageperenoel.modele.personnage;

import villageperenoel.modele.enums.Sexe;

/**
 * Humanoïde : lutin, elfe postier, fée de Noël ou enfant visiteur
 * Les humanoïdes peuvent être dévorés lors d'une rencontre funèbre
 */
public abstract class Humanoide extends Personnage {

    /**
     * Constructeur
     *
     * @param nom   nom
     * @param sexe sexe
     * @param age    âge
     */
    public Humanoide(String nom, Sexe sexe, int age) {
        super(nom, sexe, age);
    }
}
