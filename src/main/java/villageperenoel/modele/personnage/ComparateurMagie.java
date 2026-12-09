package villageperenoel.modele.personnage;

import java.util.Comparator;

/**
 * Compare deux personnages selon leur magie de Noël (utilisé pour le classement)
 */
public class ComparateurMagie implements Comparator<Personnage> {

    /**
     * @param a premier personnage
     * @param b second personnage
     * @return un nombre négatif, nul ou positif selon que a a moins, autant ou plus de magie que b
     */
    @Override
    public int compare(Personnage a, Personnage b) {
        return a.getMagie() - b.getMagie();
    }
}
