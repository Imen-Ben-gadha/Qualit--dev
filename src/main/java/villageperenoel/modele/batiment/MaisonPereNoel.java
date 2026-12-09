package villageperenoel.modele.batiment;

import villageperenoel.modele.personnage.Personnage;

/**
 * Maison du Père Noël : bâtiment unique ne pouvant accueillir aucun personnage
 */
public class MaisonPereNoel extends Batiment {

    /**
     * Constructeur
     *
     * @param nom nom
     * @param superficie superficie en m²
     */
    public MaisonPereNoel(String nom, double superficie) {
        super(nom, superficie, 0, false);
    }

    @Override
    public boolean peutAccueillir(Personnage personnage) {
        return false;
    }

    @Override
    public void faireActivite(Personnage personnage) {
    }

    @Override
    public boolean estUnique() {
        return true;
    }
}
