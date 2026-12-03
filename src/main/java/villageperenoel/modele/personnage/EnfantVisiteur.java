/**
 * Enfant visiteur : il se divertit partout où il va
 * et sa magie de Noël compte double
 */
package villageperenoel.modele.personnage;

import villageperenoel.modele.enums.Sexe;

public final class EnfantVisiteur extends Humanoide implements Divertissant {

    /**
     * Constructeur
     *
     * @param nom   nom
     * @param sexe sexe
     * @param age    âge
     */
    public EnfantVisiteur(String nom, Sexe sexe, int age) {
        super(nom, sexe, age);
    }

    @Override
    public String getSon() {
        return "Youpiii !";
    }

    @Override
    public void seDivertir() {
        this.faireActivitePropre();
        System.out.println(this.getNom() + " s'amuse.");
    }

    /**
     * Redéfinition (polymorphisme d'héritage) : la magie gagnée compte double
     *
     * @param valeur quantité ajoutée
     */
    @Override
    public void augmenterMagie(int valeur) {
        super.augmenterMagie(valeur * 2);
    }
}