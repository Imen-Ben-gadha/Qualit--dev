package villageperenoel.modele.batiment;

import villageperenoel.modele.personnage.FeeDeNoel;
import villageperenoel.modele.personnage.Lutin;
import villageperenoel.modele.personnage.Personnage;
import villageperenoel.modele.personnage.Travailleur;

/**
 * Atelier de fabrication : lieu de travail des lutins et des fées de Noël,
 * interdit aux créatures
 */
public class Atelier extends Batiment {

    /**
     * Constructeur
     *
     * @param nom     nom
     * @param superficie     superficie en m²
     * @param capacite capacité d'accueil
     */
    public Atelier(String nom, double superficie, int capacite) {
        super(nom, superficie, capacite, false);
    }

    @Override
    public boolean peutAccueillir(Personnage personnage) {
        return personnage instanceof Lutin || personnage instanceof FeeDeNoel;
    }

    @Override
    public void faireActivite(Personnage personnage) {
        Travailleur travailleur = (Travailleur) personnage;
        travailleur.travailler();
    }
}
