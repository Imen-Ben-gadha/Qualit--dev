package villageperenoel.exception;

/**
 * Exception levée quand un bâtiment ne peut pas être entretenu
 * (il n'est pas sale, il n'est pas vide ou il ne nécessite pas d'entretien)
 */
public class EntretienImpossibleException extends BatimentException {

    /**
     * Constructeur avec le message d'erreur
     *
     * @param message description de l'erreur
     */
    public EntretienImpossibleException(String message) {
        super(message);
    }
}
