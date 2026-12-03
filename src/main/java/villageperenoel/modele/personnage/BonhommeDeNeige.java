/**
 * Bonhomme de neige vivant : il fond s'il reste trop longtemps en intérieur
 */
package villageperenoel.modele.personnage;

import villageperenoel.modele.enums.Sexe;

public final class BonhommeDeNeige extends Creature implements EtreFantastique {
    public static final int TOURS_MAX_INTERIEUR = 3;   // Tours en intérieur au-delà desquels il fond

    private int toursEnInterieur;   // Tours passés d'affilée en intérieur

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

    // Accesseur
    public int getToursEnInterieur() { return this.toursEnInterieur; }
}