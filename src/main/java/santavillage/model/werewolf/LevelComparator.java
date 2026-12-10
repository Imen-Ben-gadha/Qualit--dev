package santavillage.model.werewolf;

import java.util.Comparator;

import santavillage.model.character.Werewolf;

/**
 * Compare deux lycanthropes selon leur niveau (utilisé par le tri de la meute)
 */
public class LevelComparator implements Comparator<Werewolf> {

    @Override
    public int compare(Werewolf a, Werewolf b) {
        return a.getLevel() - b.getLevel();
    }
}
