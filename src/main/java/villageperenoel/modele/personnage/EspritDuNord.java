/**
 * Esprit du Nord : créature fantastique des aurores boréales
 */
package villageperenoel.modele.personnage;

import villageperenoel.modele.enums.Sexe;

public final class EspritDuNord extends Creature implements EtreFantastique {

    /**
     * Constructeur
     *
     * @param nom   nom
     * @param sexe sexe
     * @param age    âge
     */
    public EspritDuNord(String nom, Sexe sexe, int age) {
        super(nom, sexe, age);
    }

    @Override
    public String getSon() {
        return "Ouuuuu...";
    }

    @Override
    public int getDangerosite() {
        return 3;
    }

    @Override
    public void seComporterEnEtreFantastique() {
        this.faireActivitePropre();
        System.out.println(this.getNom() + " danse dans les aurores boréales.");
    }
}