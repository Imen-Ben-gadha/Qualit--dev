package santavillage.exception;

/**
 * Exception levée quand une action sur un bâtiment est impossible
 * Hérite de Exception : elle est vérifiée par le compilateur (try/catch ou throws obligatoire)
 */
public class BuildingException extends Exception {

    /**
     * Constructeur avec le message d'erreur
     *
     * @param message description de l'erreur
     */
    public BuildingException(String message) {
        super(message);
    }
}
