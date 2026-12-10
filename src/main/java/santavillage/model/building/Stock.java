package santavillage.model.building;

import java.util.HashMap;

/**
 * Stock générique : compte des quantités d'éléments de type T,
 * avec une quantité maximale par élément
 * Exemple : Stock&lt;Food&gt; pour la réserve de nourriture
 *
 * @param <T> type des éléments stockés
 * Une HashMap car on retrouve directement la quantité de chaque élément par sa clé
 */
public class Stock<T> {
    private final HashMap<T, Integer> quantities;
    private final int maxQuantity;

    /**
     * Constructeur : le stock est vide
     *
     * @param maxQuantity quantité maximale pour chaque élément
     */
    public Stock(int maxQuantity) {
        this.maxQuantity = maxQuantity;
        this.quantities = new HashMap<T, Integer>();
    }

    /**
     * Ajoute des éléments sans dépasser la quantité maximale
     *
     * @param element  élément ajouté
     * @param quantity quantité voulue
     * @return la quantité réellement ajoutée
     */
    public int add(T element, int quantity) {
        int current = this.getQuantity(element);
        int added = Math.min(quantity, this.maxQuantity - current);
        this.quantities.put(element, current + added);
        return added;
    }

    /**
     * Retire un élément du stock
     *
     * @param element élément retiré
     * @return vrai s'il y en avait au moins un
     */
    public boolean remove(T element) {
        int current = this.getQuantity(element);
        if (current == 0) {
            return false;
        }
        this.quantities.put(element, current - 1);
        return true;
    }

    /**
     * @param element élément cherché
     * @return la quantité en stock (0 si absent)
     */
    public int getQuantity(T element) {
        Integer quantity = this.quantities.get(element);
        if (quantity == null) {
            return 0;
        }
        return quantity;
    }

    public int getMaxQuantity() { return this.maxQuantity; }
}
