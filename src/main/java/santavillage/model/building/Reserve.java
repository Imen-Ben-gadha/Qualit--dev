package santavillage.model.building;

import santavillage.model.enums.Food;
import santavillage.model.character.GameCharacter;

/**
 * Réserve : bâtiment ne pouvant accueillir aucun personnage,
 * qui stocke différentes sortes de nourriture en quantités limitées
 * Ne nécessite pas d'entretien
 */
public class Reserve extends Building {
    private final Stock<Food> stock;

    /**
     * Constructeur : la réserve est vide
     *
     * @param name                 nom
     * @param area                 superficie en m²
     * @param maxQuantityPerKind   quantité maximale de chaque sorte de nourriture
     */
    public Reserve(String name, double area, int maxQuantityPerKind) {
        super(name, area, 0, false);
        this.stock = new Stock<Food>(maxQuantityPerKind);
    }

    @Override
    public boolean canWelcome(GameCharacter character) {
        return false;
    }

    @Override
    public void doActivity(GameCharacter character) {
    }

    @Override
    public boolean needsMaintenance() {
        return false;
    }

    /**
     * Ajoute de la nourriture
     *
     * @param food     sorte de nourriture
     * @param quantity quantité voulue
     * @return la quantité réellement ajoutée
     */
    public int add(Food food, int quantity) {
        return this.stock.add(food, quantity);
    }

    /**
     * Prend une nourriture disponible (la première trouvée)
     *
     * @return la nourriture prise, ou null si la réserve est vide
     */
    public Food takeFood() {
        for (Food food : Food.values()) {
            if (this.stock.remove(food)) {
                return food;
            }
        }
        return null;
    }

    /**
     * @param food sorte de nourriture
     * @return la quantité en stock
     */
    public int getQuantity(Food food) {
        return this.stock.getQuantity(food);
    }

    @Override
    public void display() {
        super.display();
        for (Food food : Food.values()) {
            System.out.println("   " + food + " : " + this.getQuantity(food));
        }
    }
}
