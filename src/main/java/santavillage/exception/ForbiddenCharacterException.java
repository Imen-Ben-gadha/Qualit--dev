package santavillage.exception;

/**
 * Exception levée quand un personnage n'a pas le droit d'entrer dans un bâtiment
 */
public class ForbiddenCharacterException extends BuildingException {

    /**
     * Constructeur avec le message d'erreur
     *
     * @param message description de l'erreur
     */
    public ForbiddenCharacterException(String message) {
        super(message);
    }
}
