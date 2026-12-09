package villageperenoel.modele.lycanthrope;

import java.util.Comparator;

import villageperenoel.modele.personnage.Lycanthrope;

/**
 * Compare deux lycanthropes selon leur niveau (utilisé par le tri de la meute)
 */
public class ComparateurNiveau implements Comparator<Lycanthrope> {

    @Override
    public int compare(Lycanthrope a, Lycanthrope b) {
        return a.getNiveau() - b.getNiveau();
    }
}
