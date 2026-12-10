package villageperenoel.modele.lycanthrope;

import java.util.ArrayList;
import java.util.Random;

import villageperenoel.modele.enums.CategorieAge;
import villageperenoel.modele.enums.Sexe;
import villageperenoel.modele.personnage.Lycanthrope;

/**
 * Couple α d'une meute : le seul couple légitime, qui a le droit de se reproduire
 */
public class CoupleAlpha {
    /** Une portée compte de 1 à 7 louveteaux */
    private static final int PORTEE_MAX = 7;
    /** Force des jeunes entre 10 et 39 : plus faibles que les adultes */
    private static final int FORCE_MIN_JEUNE = 10;
    private static final int ECART_FORCE_JEUNE = 30;

    /** Compteur partagé (static) pour donner un nom unique à chaque louveteau */
    private static int compteurJeunes = 0;

    private final Lycanthrope male;
    private final Lycanthrope femelle;

    /**
     * Constructeur
     *
     * @param male   mâle α
     * @param femelle femelle α
     */
    public CoupleAlpha(Lycanthrope male, Lycanthrope femelle) {
        this.male = male;
        this.femelle = femelle;
    }

    /**
     * Reproduction : une portée compte de 1 à 7 jeunes
     *
     * @param aleatoire générateur aléatoire
     * @return les jeunes nés (sans meute ni rang pour l'instant)
     */
    public ArrayList<Lycanthrope> reproduire(Random aleatoire) {
        ArrayList<Lycanthrope> portee = new ArrayList<Lycanthrope>();
        int nombre = 1 + aleatoire.nextInt(PORTEE_MAX);
        for (int i = 0; i < nombre; i++) {
            compteurJeunes = compteurJeunes + 1;
            Sexe sexe = Sexe.MALE;
            if (aleatoire.nextBoolean()) {
                sexe = Sexe.FEMELLE;
            }
            int force = FORCE_MIN_JEUNE + aleatoire.nextInt(ECART_FORCE_JEUNE);
            portee.add(new Lycanthrope("Louveteau" + compteurJeunes, sexe, 0,
                    CategorieAge.JEUNE, force, aleatoire.nextDouble()));
        }
        System.out.println(this.male.getNom() + " et " + this.femelle.getNom()
                + " ont " + nombre + " louveteau(x) !");
        return portee;
    }

    /**
     * @param lycanthrope lycanthrope cherché
     * @return vrai s'il fait partie du couple
     */
    public boolean contient(Lycanthrope lycanthrope) {
        return this.male == lycanthrope || this.femelle == lycanthrope;
    }

    /**
     * Affiche les caractéristiques du couple
     */
    public void afficher() {
        System.out.println(this);
    }

    public Lycanthrope getMale() { return this.male; }
    public Lycanthrope getFemelle() { return this.femelle; }

    @Override
    public String toString() {
        return "Couple α : " + this.male.getNom() + " et " + this.femelle.getNom();
    }
}
