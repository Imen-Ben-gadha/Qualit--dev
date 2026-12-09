package villageperenoel.exception;

/**
 * Exception levée quand une action sur un bâtiment est impossible
 * Hérite de Exception : elle est vérifiée par le compilateur (try/catch ou throws obligatoire)
 */
public class BatimentException extends Exception {

    /**
     * Constructeur avec le message d'erreur
     *
     * @param message description de l'erreur
     */
    public BatimentException(String message) {
        super(message);
    }
}
