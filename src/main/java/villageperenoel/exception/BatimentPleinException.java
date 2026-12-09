package villageperenoel.exception;

/**
 * Exception levée quand un bâtiment a atteint sa capacité d'accueil
 */
public class BatimentPleinException extends BatimentException {

    /**
     * Constructeur avec le message d'erreur
     *
     * @param message description de l'erreur
     */
    public BatimentPleinException(String message) {
        super(message);
    }
}
