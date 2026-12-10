package villageperenoel.modele.batiment;

import java.util.HashMap;

/**
 * Stock générique : compte des quantités d'éléments de type T,
 * avec une quantité maximale par élément
 * Exemple : Stock&lt;Nourriture&gt; pour la réserve de nourriture
 *
 * @param <T> type des éléments stockés
 * Une HashMap car on retrouve directement la quantité de chaque élément par sa clé
 */
public class Stock<T> {
    private final HashMap<T, Integer> quantites;
    private final int quantiteMax;

    /**
     * Constructeur : le stock est vide
     *
     * @param quantiteMax quantité maximale pour chaque élément
     */
    public Stock(int quantiteMax) {
        this.quantiteMax = quantiteMax;
        this.quantites = new HashMap<T, Integer>();
    }

    /**
     * Ajoute des éléments sans dépasser la quantité maximale
     *
     * @param element  élément ajouté
     * @param quantite quantité voulue
     * @return la quantité réellement ajoutée
     */
    public int ajouter(T element, int quantite) {
        int actuelle = this.getQuantite(element);
        int ajoute = Math.min(quantite, this.quantiteMax - actuelle);
        this.quantites.put(element, actuelle + ajoute);
        return ajoute;
    }

    /**
     * Retire un élément du stock
     *
     * @param element élément retiré
     * @return vrai s'il y en avait au moins un
     */
    public boolean retirer(T element) {
        int actuelle = this.getQuantite(element);
        if (actuelle == 0) {
            return false;
        }
        this.quantites.put(element, actuelle - 1);
        return true;
    }

    /**
     * @param element élément cherché
     * @return la quantité en stock (0 si absent)
     */
    public int getQuantite(T element) {
        Integer quantite = this.quantites.get(element);
        if (quantite == null) {
            return 0;
        }
        return quantite;
    }

    public int getQuantiteMax() { return this.quantiteMax; }
}
