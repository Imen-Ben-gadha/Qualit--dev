package santavillage.model.building;

import santavillage.model.character.Entertainer;
import santavillage.model.character.Humanoid;
import santavillage.model.character.GameCharacter;

/**
 * Boutique de jouets : lieu de divertissement interdit aux créatures
 */
public class ToyShop extends Building {

    /**
     * Constructeur
     *
     * @param name     nom
     * @param area     superficie en m²
     * @param capacity capacité d'accueil
     */
    public ToyShop(String name, double area, int capacity) {
        super(name, area, capacity, false);
    }

    @Override
    public boolean canWelcome(GameCharacter character) {
        return character instanceof Humanoid;
    }

    @Override
    public void doActivity(GameCharacter character) {
        if (character instanceof Entertainer) {
            Entertainer entertainer = (Entertainer) character;
            entertainer.haveFun();
        }
    }

    @Override
    public boolean isEntertainmentPlace() {
        return true;
    }
}
