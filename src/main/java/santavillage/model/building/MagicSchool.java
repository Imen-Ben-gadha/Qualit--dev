package santavillage.model.building;

import santavillage.model.character.FantasticBeing;
import santavillage.model.character.GameCharacter;

/**
 * École de magie : lieu qui permet de se comporter librement en être fantastique
 */
public class MagicSchool extends Building {

    /**
     * Constructeur
     *
     * @param name     nom
     * @param area     superficie en m²
     * @param capacity capacité d'accueil
     */
    public MagicSchool(String name, double area, int capacity) {
        super(name, area, capacity, false);
    }

    @Override
    public boolean canWelcome(GameCharacter character) {
        return true;
    }

    @Override
    public void doActivity(GameCharacter character) {
        if (character instanceof FantasticBeing) {
            FantasticBeing being = (FantasticBeing) character;
            being.behaveAsFantasticBeing();
        }
    }
}
