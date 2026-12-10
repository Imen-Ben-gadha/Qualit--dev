package santavillage.exception;

/**
 * Exception levée quand un bâtiment a atteint sa capacité d'accueil
 */
public class BuildingFullException extends BuildingException {

    /**
     * Constructeur avec le message d'erreur
     *
     * @param message description de l'erreur
     */
    public BuildingFullException(String message) {
        super(message);
    }
}
