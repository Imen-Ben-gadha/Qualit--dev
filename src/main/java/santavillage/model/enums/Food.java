package santavillage.model.enums;

/**
 * Sortes de nourriture du village, chacune avec sa valeur nutritive
 * Le gruau d'avoine est un vrai repas (le plus nourrissant) ; les friandises nourrissent peu
 */
public enum Food {
    COOKIE(10),
    HOT_CHOCOLATE(15),
    MARSHMALLOW(6),
    OATMEAL(25),
    BARLEY_SUGAR(5),
    CANDY(4);

    private final int nutritionalValue;

    /**
     * Constructeur avec la valeur nutritive
     *
     * @param nutritionalValue faim retirée quand on mange cette nourriture
     */
    Food(int nutritionalValue) {
        this.nutritionalValue = nutritionalValue;
    }

    /**
     * @return la valeur nutritive
     */
    public int getNutritionalValue() {
        return this.nutritionalValue;
    }
}
