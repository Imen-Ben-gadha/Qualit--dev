package santavillage.model.building;

import santavillage.model.character.GameCharacter;

/**
 * Maison du Père Noël : bâtiment unique ne pouvant accueillir aucun personnage
 */
public class SantaHouse extends Building {

    /**
     * Constructeur
     *
     * @param name nom
     * @param area superficie en m²
     */
    public SantaHouse(String name, double area) {
        super(name, area, 0, false);
    }

    @Override
    public boolean canWelcome(GameCharacter character) {
        return false;
    }

    @Override
    public void doActivity(GameCharacter character) {
    }

    @Override
    public boolean isUnique() {
        return true;
    }
}
