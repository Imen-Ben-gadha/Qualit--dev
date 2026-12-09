package villageperenoel.exception;

/**
 * Exception levée quand un bâtiment ne peut pas être construit dans le village
 * (plus de place, capacité dépassée ou bâtiment unique déjà présent)
 */
public class VillageException extends Exception {

    /**
     * Constructeur avec le message d'erreur
     *
     * @param message description de l'erreur
     */
    public VillageException(String message) {
        super(message);
    }
}
