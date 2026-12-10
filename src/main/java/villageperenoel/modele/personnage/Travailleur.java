package villageperenoel.modele.personnage;

/**
 * Personnage qui peut travailler (lutin, elfe postier, fée de Noël)
 * Interface car un personnage peut avoir plusieurs capacités (le lutin a les trois)
 */
public interface Travailleur {

    /**
     * Travaille, ce qui augmente la magie de Noël
     */
    void travailler();
}
