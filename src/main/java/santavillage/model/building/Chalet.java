package santavillage.model.building;

import santavillage.model.enums.Sex;
import santavillage.model.character.Humanoid;
import santavillage.model.character.GameCharacter;

/**
 * Chalet dortoir non mixte : permet aux humanoïdes d'un seul sexe de se reposer
 */
public class Chalet extends Building {
    private final Sex sex;

    /**
     * Constructeur
     *
     * @param name     nom
     * @param area     superficie en m²
     * @param capacity capacité d'accueil
     * @param sex   sexe des personnages acceptés
     */
    public Chalet(String name, double area, int capacity, Sex sex) {
        super(name, area, capacity, false);
        this.sex = sex;
    }

    @Override
    public boolean canWelcome(GameCharacter character) {
        return character instanceof Humanoid && character.getSex() == this.sex;
    }

    @Override
    public void doActivity(GameCharacter character) {
        character.rest();
    }

    public Sex getSex() { return this.sex; }
}
