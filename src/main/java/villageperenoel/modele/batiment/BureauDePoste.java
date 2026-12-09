package villageperenoel.modele.batiment;

import villageperenoel.modele.personnage.ElfePostier;
import villageperenoel.modele.personnage.Personnage;

/**
 * Bureau de poste : lieu de travail des elfes postiers, interdit aux créatures
 */
public class BureauDePoste extends Batiment {

    /**
     * Constructeur
     *
     * @param nom     nom
     * @param superficie     superficie en m²
     * @param capacite capacité d'accueil
     */
    public BureauDePoste(String nom, double superficie, int capacite) {
        super(nom, superficie, capacite, false);
    }

    @Override
    public boolean peutAccueillir(Personnage personnage) {
        return personnage instanceof ElfePostier;
    }

    @Override
    public void faireActivite(Personnage personnage) {
        ElfePostier elfePostier = (ElfePostier) personnage;
        elfePostier.travailler();
    }
}
