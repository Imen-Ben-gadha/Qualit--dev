package villageperenoel.modele.personnage;

import villageperenoel.modele.enums.Sexe;

/**
 * Lycanthrope (loup-garou) : créature du village, la plus dangereuse
 * Il sera complété dans le TD4 (meute, rang, force, hurlements...)
 */
public class Lycanthrope extends Creature implements EtreFantastique {

    /**
     * Constructeur
     *
     * @param nom nom
     * @param sexe sexe
     * @param age âge
     */
    public Lycanthrope(String nom, Sexe sexe, int age) {
        super(nom, sexe, age);
    }

    @Override
    public String getSon() {
        return "Aouuuuuh !";
    }

    @Override
    public int getDangerosite() {
        return 5;
    }

    @Override
    public void seComporterEnEtreFantastique() {
        this.faireActivitePropre();
        System.out.println(this.getNom() + " hurle à la lune.");
    }
}
