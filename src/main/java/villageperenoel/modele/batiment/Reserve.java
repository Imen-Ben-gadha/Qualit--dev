package villageperenoel.modele.batiment;

import villageperenoel.modele.enums.Nourriture;
import villageperenoel.modele.personnage.Personnage;

/**
 * Réserve : bâtiment ne pouvant accueillir aucun personnage,
 * qui stocke différentes sortes de nourriture en quantités limitées
 * Ne nécessite pas d'entretien
 */
public class Reserve extends Batiment {
    private final Stock<Nourriture> stock;

    /**
     * Constructeur : la réserve est vide
     *
     * @param nom                 nom
     * @param superficie                 superficie en m²
     * @param quantiteMaxParSorte   quantité maximale de chaque sorte de nourriture
     */
    public Reserve(String nom, double superficie, int quantiteMaxParSorte) {
        super(nom, superficie, 0, false);
        this.stock = new Stock<Nourriture>(quantiteMaxParSorte);
    }

    @Override
    public boolean peutAccueillir(Personnage personnage) {
        return false;
    }

    @Override
    public void faireActivite(Personnage personnage) {
    }

    @Override
    public boolean necessiteEntretien() {
        return false;
    }

    /**
     * Ajoute de la nourriture
     *
     * @param nourriture     sorte de nourriture
     * @param quantite quantité voulue
     * @return la quantité réellement ajoutée
     */
    public int ajouter(Nourriture nourriture, int quantite) {
        return this.stock.ajouter(nourriture, quantite);
    }

    /**
     * Prend une nourriture disponible (la première trouvée)
     *
     * @return la nourriture prise, ou null si la réserve est vide
     */
    public Nourriture prendreNourriture() {
        for (Nourriture nourriture : Nourriture.values()) {
            if (this.stock.retirer(nourriture)) {
                return nourriture;
            }
        }
        return null;
    }

    /**
     * @param nourriture sorte de nourriture
     * @return la quantité en stock
     */
    public int getQuantite(Nourriture nourriture) {
        return this.stock.getQuantite(nourriture);
    }

    @Override
    public void afficher() {
        super.afficher();
        for (Nourriture nourriture : Nourriture.values()) {
            System.out.println("   " + nourriture + " : " + this.getQuantite(nourriture));
        }
    }
}
