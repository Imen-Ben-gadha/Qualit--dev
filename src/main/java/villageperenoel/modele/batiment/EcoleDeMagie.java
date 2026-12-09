package villageperenoel.modele.batiment;

import villageperenoel.modele.personnage.EtreFantastique;
import villageperenoel.modele.personnage.Personnage;

/**
 * École de magie : lieu qui permet de se comporter librement en être fantastique
 */
public class EcoleDeMagie extends Batiment {

    /**
     * Constructeur
     *
     * @param nom     nom
     * @param superficie     superficie en m²
     * @param capacite capacité d'accueil
     */
    public EcoleDeMagie(String nom, double superficie, int capacite) {
        super(nom, superficie, capacite, false);
    }

    @Override
    public boolean peutAccueillir(Personnage personnage) {
        return true;
    }

    @Override
    public void faireActivite(Personnage personnage) {
        if (personnage instanceof EtreFantastique) {
            EtreFantastique etre = (EtreFantastique) personnage;
            etre.seComporterEnEtreFantastique();
        }
    }
}
