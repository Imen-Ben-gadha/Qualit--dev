package villageperenoel.modele.batiment;

import villageperenoel.modele.personnage.Divertissant;
import villageperenoel.modele.personnage.Humanoide;
import villageperenoel.modele.personnage.Personnage;

/**
 * Boutique de jouets : lieu de divertissement interdit aux créatures
 */
public class BoutiqueDeJouets extends Batiment {

    /**
     * Constructeur
     *
     * @param nom     nom
     * @param superficie     superficie en m²
     * @param capacite capacité d'accueil
     */
    public BoutiqueDeJouets(String nom, double superficie, int capacite) {
        super(nom, superficie, capacite, false);
    }

    @Override
    public boolean peutAccueillir(Personnage personnage) {
        return personnage instanceof Humanoide;
    }

    @Override
    public void faireActivite(Personnage personnage) {
        if (personnage instanceof Divertissant) {
            Divertissant divertissant = (Divertissant) personnage;
            divertissant.seDivertir();
        }
    }

    @Override
    public boolean estLieuDeDivertissement() {
        return true;
    }
}
