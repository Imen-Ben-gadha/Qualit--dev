package villageperenoel.modele.personnage;

import villageperenoel.modele.enums.Sexe;

/**
 * Bonhomme de neige vivant : il fond s'il reste trop longtemps en intérieur
 */
public class BonhommeDeNeige extends Creature implements EtreFantastique {
    /** 3 tours : le joueur a le temps de le ressortir avant qu'il fonde */
    public static final int TOURS_MAX_INTERIEUR = 3;

    private int toursEnInterieur;

    /**
     * Constructeur
     *
     * @param nom   nom
     * @param sexe sexe
     * @param age    âge
     */
    public BonhommeDeNeige(String nom, Sexe sexe, int age) {
        super(nom, sexe, age);
        this.toursEnInterieur = 0;
    }

    @Override
    public String getSon() {
        return "Crrrouch !";
    }

    /** 2 : peu dangereux, mais plus qu'un renne car c'est une créature magique */
    @Override
    public int getDangerosite() {
        return 2;
    }

    @Override
    public void seComporterEnEtreFantastique() {
        this.faireActivitePropre();
        System.out.println(this.getNom() + " fait tourbillonner la neige.");
    }

    /**
     * Fait passer un tour au bonhomme de neige
     *
     * @param enInterieur vrai s'il est dans un bâtiment fermé
     * @return vrai s'il vient de fondre
     */
    public boolean passerUnTour(boolean enInterieur) {
        if (enInterieur) {
            this.toursEnInterieur = this.toursEnInterieur + 1;
        } else {
            this.toursEnInterieur = 0;
        }
        if (this.isVivant() && this.toursEnInterieur > TOURS_MAX_INTERIEUR) {
            this.mourir();
            return true;
        }
        return false;
    }

    public int getToursEnInterieur() { return this.toursEnInterieur; }
}
