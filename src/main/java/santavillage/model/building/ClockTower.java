package santavillage.model.building;

import java.util.ArrayList;

import santavillage.model.character.GameCharacter;
import santavillage.model.village.Clock;

/**
 * Tour de l'horloge : bâtiment unique ne pouvant accueillir aucun personnage
 * Comptabilise le niveau total de magie de Noël du village et donne l'heure
 */
public class ClockTower extends Building {

    /**
     * Constructeur
     *
     * @param name nom
     * @param area superficie en m²
     */
    public ClockTower(String name, double area) {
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

    /**
     * Additionne la magie de Noël de tous les personnages vivants du village
     *
     * @param buildings bâtiments du village
     * @return la magie de Noël totale
     */
    public int countMagic(ArrayList<Building> buildings) {
        int total = 0;
        for (Building building : buildings) {
            for (GameCharacter character : building.getCharacters()) {
                if (character.isAlive()) {
                    total = total + character.getMagic();
                }
            }
        }
        return total;
    }

    /**
     * @param clock horloge du village
     * @return l'heure actuelle
     */
    public String tellTime(Clock clock) {
        return "Il est " + clock.getTime() + ".";
    }
}
