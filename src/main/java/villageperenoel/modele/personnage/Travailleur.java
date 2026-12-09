package villageperenoel.modele.personnage;

/**
 * Personnage qui peut travailler (lutin, elfe postier, fée de Noël)
 */
public interface Travailleur {

    /**
     * Travaille, ce qui augmente la magie de Noël
     */
    void travailler();
}
