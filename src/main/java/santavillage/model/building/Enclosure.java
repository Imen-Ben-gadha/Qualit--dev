package santavillage.model.building;

import santavillage.model.character.Creature;
import santavillage.model.character.GameCharacter;

/**
 * Enclos : certains sont ouverts, n'accueille qu'un type de créature à la fois
 * et leur permet de se reposer
 */
public class Enclosure extends Building {

    /**
     * Constructeur
     *
     * @param name     nom
     * @param area     superficie en m²
     * @param capacity capacité d'accueil
     * @param open     vrai si l'enclos est ouvert
     */
    public Enclosure(String name, double area, int capacity, boolean open) {
        super(name, area, capacity, open);
    }

    @Override
    public boolean canWelcome(GameCharacter character) {
        if (!(character instanceof Creature)) {
            return false;
        }
        if (this.isEmpty()) {
            return true;
        }
        GameCharacter first = this.getCharacters().get(0);
        return first.getClass() == character.getClass();
    }

    @Override
    public void doActivity(GameCharacter character) {
        character.rest();
    }
}
