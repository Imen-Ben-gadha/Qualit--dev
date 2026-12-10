package santavillage.model.building;

import santavillage.model.enums.Food;
import santavillage.model.character.GameCharacter;

/**
 * Confiserie : permet à tous les personnages de se restaurer
 * avec la nourriture d'une réserve
 */
public class CandyShop extends Building {
    private final Reserve reserve;

    /**
     * Constructeur
     *
     * @param name       nom
     * @param area       superficie en m²
     * @param capacity   capacité d'accueil
     * @param reserve réserve qui fournit la nourriture
     */
    public CandyShop(String name, double area, int capacity, Reserve reserve) {
        super(name, area, capacity, false);
        this.reserve = reserve;
    }

    @Override
    public boolean canWelcome(GameCharacter character) {
        return true;
    }

    @Override
    public void doActivity(GameCharacter character) {
        character.startActivity();
        if (character.getHunger() == 0) {
            return;
        }
        Food food = this.reserve.takeFood();
        if (food == null) {
            System.out.println(character.getName() + " a faim mais la réserve est vide !");
        } else {
            character.eat(food);
            System.out.println(character.getName() + " mange : " + food);
        }
    }
}
