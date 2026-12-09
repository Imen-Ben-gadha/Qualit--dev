package villageperenoel.modele.batiment;

import villageperenoel.modele.personnage.Creature;
import villageperenoel.modele.personnage.Personnage;

/**
 * Enclos : certains sont ouverts, n'accueille qu'un type de créature à la fois
 * et leur permet de se reposer
 */
public class Enclos extends Batiment {

    /**
     * Constructeur
     *
     * @param nom     nom
     * @param superficie     superficie en m²
     * @param capacite capacité d'accueil
     * @param ouvert     vrai si l'enclos est ouvert
     */
    public Enclos(String nom, double superficie, int capacite, boolean ouvert) {
        super(nom, superficie, capacite, ouvert);
    }

    @Override
    public boolean peutAccueillir(Personnage personnage) {
        if (!(personnage instanceof Creature)) {
            return false;
        }
        if (this.estVide()) {
            return true;
        }
        Personnage premier = this.getPersonnages().get(0);
        return premier.getClass() == personnage.getClass();
    }

    @Override
    public void faireActivite(Personnage personnage) {
        personnage.seReposer();
    }
}
