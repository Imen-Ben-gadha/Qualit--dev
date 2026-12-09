package villageperenoel.modele.batiment;

import villageperenoel.modele.enums.Nourriture;
import villageperenoel.modele.personnage.Personnage;

/**
 * Confiserie : permet à tous les personnages de se restaurer
 * avec la nourriture d'une réserve
 */
public class Confiserie extends Batiment {
    private final Reserve reserve;

    /**
     * Constructeur
     *
     * @param nom       nom
     * @param superficie       superficie en m²
     * @param capacite   capacité d'accueil
     * @param reserve réserve qui fournit la nourriture
     */
    public Confiserie(String nom, double superficie, int capacite, Reserve reserve) {
        super(nom, superficie, capacite, false);
        this.reserve = reserve;
    }

    @Override
    public boolean peutAccueillir(Personnage personnage) {
        return true;
    }

    @Override
    public void faireActivite(Personnage personnage) {
        personnage.seMettreEnActivite();
        if (personnage.getFaim() == 0) {
            return;
        }
        Nourriture nourriture = this.reserve.prendreNourriture();
        if (nourriture == null) {
            System.out.println(personnage.getNom() + " a faim mais la réserve est vide !");
        } else {
            personnage.seRestaurer(nourriture);
            System.out.println(personnage.getNom() + " mange : " + nourriture);
        }
    }
}
