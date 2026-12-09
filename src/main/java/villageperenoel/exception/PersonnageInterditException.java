package villageperenoel.exception;

/**
 * Exception levée quand un personnage n'a pas le droit d'entrer dans un bâtiment
 */
public class PersonnageInterditException extends BatimentException {

    /**
     * Constructeur avec le message d'erreur
     *
     * @param message description de l'erreur
     */
    public PersonnageInterditException(String message) {
        super(message);
    }
}
