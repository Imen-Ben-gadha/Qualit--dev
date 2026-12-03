/**
 * Fée de Noël : elle travaille à l'atelier et se comporte en être fantastique
 */
package villageperenoel.modele.personnage;

import villageperenoel.modele.enums.Sexe;

public final class FeeDeNoel extends Humanoide implements Travailleur, EtreFantastique {

    /**
     * Constructeur
     *
     * @param nom   nom
     * @param sexe sexe
     * @param age    âge
     */
    public FeeDeNoel(String nom, Sexe sexe, int age) {
        super(nom, sexe, age);
    }

    @Override
    public String getSon() {
        return "Bling bling !";
    }

    @Override
    public void travailler() {
        this.faireActivitePropre();
        this.setAuTravail(true);
        System.out.println(this.getNom() + " ensorcelle des jouets.");
    }

    @Override
    public void seComporterEnEtreFantastique() {
        this.faireActivitePropre();
        System.out.println(this.getNom() + " virevolte dans les paillettes.");
    }
}