package santavillage.exception;

/**
 * Exception levée quand un bâtiment ne peut pas être entretenu
 * (il n'est pas sale, il n'est pas vide ou il ne nécessite pas d'entretien)
 */
public class MaintenanceImpossibleException extends BuildingException {

    /**
     * Constructeur avec le message d'erreur
     *
     * @param message description de l'erreur
     */
    public MaintenanceImpossibleException(String message) {
        super(message);
    }
}
