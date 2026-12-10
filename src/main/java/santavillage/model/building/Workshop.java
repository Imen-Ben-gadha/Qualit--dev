package santavillage.model.building;

import santavillage.model.character.ChristmasFairy;
import santavillage.model.character.Elf;
import santavillage.model.character.GameCharacter;
import santavillage.model.character.Worker;

/**
 * Atelier de fabrication : lieu de travail des lutins et des fées de Noël,
 * interdit aux créatures
 */
public class Workshop extends Building {

    /**
     * Constructeur
     *
     * @param name     nom
     * @param area     superficie en m²
     * @param capacity capacité d'accueil
     */
    public Workshop(String name, double area, int capacity) {
        super(name, area, capacity, false);
    }

    @Override
    public boolean canWelcome(GameCharacter character) {
        return character instanceof Elf || character instanceof ChristmasFairy;
    }

    @Override
    public void doActivity(GameCharacter character) {
        Worker worker = (Worker) character;
        worker.work();
    }
}
