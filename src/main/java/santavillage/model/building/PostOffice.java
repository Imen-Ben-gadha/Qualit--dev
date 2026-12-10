package santavillage.model.building;

import santavillage.model.character.PostalElf;
import santavillage.model.character.GameCharacter;

/**
 * Bureau de poste : lieu de travail des elfes postiers, interdit aux créatures
 */
public class PostOffice extends Building {

    /**
     * Constructeur
     *
     * @param name     nom
     * @param area     superficie en m²
     * @param capacity capacité d'accueil
     */
    public PostOffice(String name, double area, int capacity) {
        super(name, area, capacity, false);
    }

    @Override
    public boolean canWelcome(GameCharacter character) {
        return character instanceof PostalElf;
    }

    @Override
    public void doActivity(GameCharacter character) {
        PostalElf postalElf = (PostalElf) character;
        postalElf.work();
    }
}
