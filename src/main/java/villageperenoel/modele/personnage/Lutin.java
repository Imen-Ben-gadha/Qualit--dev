/**
 * Lutin : il travaille, se divertit, se comporte en être fantastique
 * et peut devenir temporairement un lutin farceur
 */
package villageperenoel.modele.personnage;

import java.util.ArrayList;

import villageperenoel.modele.enums.Sexe;
import villageperenoel.modele.enums.Farce;

public final class Lutin extends Humanoide implements Travailleur, Divertissant, EtreFantastique {
    public static final int EFFET_FARCE = 2;   // Effet d'une farce sur la magie des témoins

    private boolean farceur;   // Vrai si le lutin est farceur

    /**
     * Constructeur
     *
     * @param nom   nom
     * @param sexe sexe
     * @param age    âge
     */
    public Lutin(String nom, Sexe sexe, int age) {
        super(nom, sexe, age);
        this.farceur = false;
    }

    @Override
    public String getSon() {
        if (this.farceur) {
            return "Hi hi hi !";
        }
        return "Au travail !";
    }

    @Override
    public void travailler() {
        this.faireActivitePropre();
        this.setAuTravail(true);
        System.out.println(this.getNom() + " fabrique des jouets.");
    }

    @Override
    public void seDivertir() {
        this.faireActivitePropre();
        System.out.println(this.getNom() + " joue avec les jouets ratés.");
    }

    @Override
    public void seComporterEnEtreFantastique() {
        this.faireActivitePropre();
        System.out.println(this.getNom() + " fait scintiller ses grelots.");
    }

    /**
     * Le lutin se transforme temporairement en lutin farceur
     */
    public void devenirFarceur() {
        this.farceur = true;
    }

    /**
     * Le lutin farceur redevient sage
     */
    public void redevenirSage() {
        this.farceur = false;
    }

    /**
     * @return vrai si le lutin est farceur
     */
    public boolean isFarceur() {
        return this.farceur;
    }

    /**
     * Fait une farce : la magie des humanoïdes qui ne travaillent pas
     * augmente légèrement, celle des créatures baisse légèrement
     * Précondition : le lutin est farceur
     *
     * @param farce     farce réalisée
     * @param temoins personnages qui voient la farce
     */
    public void faireFarce(Farce farce, ArrayList<Personnage> temoins) {
        System.out.println(this.getNom() + " fait une farce : " + farce);
        for (Personnage temoin : temoins) {
            if (temoin != this) {
                if (temoin instanceof Creature) {
                    temoin.diminuerMagie(EFFET_FARCE);
                } else if (!temoin.isAuTravail()) {
                    temoin.augmenterMagie(EFFET_FARCE);
                }
            }
        }
    }
}