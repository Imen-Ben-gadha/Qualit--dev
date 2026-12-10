package santavillage.model.building;

import santavillage.model.character.Entertainer;
import santavillage.model.character.FantasticBeing;
import santavillage.model.character.GameCharacter;

/**
 * Aire de jeux : lieu de divertissement ouvert où les êtres fantastiques
 * se comportent librement ; nécessite un entretien fréquent (se salit deux fois plus vite)
 */
public class Playground extends Building {

    /**
     * Constructeur
     *
     * @param name     nom
     * @param area     superficie en m²
     * @param capacity capacité d'accueil
     */
    public Playground(String name, double area, int capacity) {
        super(name, area, capacity, true);
    }

    @Override
    public boolean canWelcome(GameCharacter character) {
        return true;
    }

    @Override
    public void doActivity(GameCharacter character) {
        if (character instanceof Entertainer) {
            Entertainer entertainer = (Entertainer) character;
            entertainer.haveFun();
        } else if (character instanceof FantasticBeing) {
            FantasticBeing being = (FantasticBeing) character;
            being.behaveAsFantasticBeing();
        }
    }

    @Override
    public boolean isEntertainmentPlace() {
        return true;
    }

    /**
     * Entretien fréquent : l'aire de jeux se salit deux fois plus vite
     */
    @Override
    public void dirty() {
        super.dirty();
        super.dirty();
    }
}
