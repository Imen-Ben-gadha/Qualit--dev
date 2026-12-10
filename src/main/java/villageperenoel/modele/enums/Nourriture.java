package villageperenoel.modele.enums;

/**
 * Sortes de nourriture du village, chacune avec sa valeur nutritive
 * Le gruau d'avoine est un vrai repas (le plus nourrissant) ; les friandises nourrissent peu
 */
public enum Nourriture {
    BISCUIT(10),
    CHOCOLAT_CHAUD(15),
    GUIMAUVE(6),
    GRUAU_AVOINE(25),
    SUCRE_ORGE(5),
    BONBON(4);

    private final int valeurNutritive;

    /**
     * Constructeur avec la valeur nutritive
     *
     * @param valeurNutritive faim retirée quand on mange cette nourriture
     */
    Nourriture(int valeurNutritive) {
        this.valeurNutritive = valeurNutritive;
    }

    /**
     * @return la valeur nutritive
     */
    public int getValeurNutritive() {
        return this.valeurNutritive;
    }
}
