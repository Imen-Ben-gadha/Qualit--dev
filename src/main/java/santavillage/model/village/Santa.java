package santavillage.model.village;

import santavillage.exception.BuildingException;
import santavillage.exception.MaintenanceImpossibleException;
import santavillage.model.building.Building;
import santavillage.model.character.GameCharacter;

/**
 * Le Père Noël : il n'y en a qu'un seul (modèle de conception Singleton)
 * Le constructeur est privé : on récupère l'unique instance avec Santa.getInstance()
 * Il ne possède pas de caractéristique
 */
public final class Santa {
    private static Santa instance = null;

    /**
     * Constructeur privé : personne d'autre ne peut créer un Père Noël
     */
    private Santa() {
    }

    /**
     * @return l'unique Père Noël (créé au premier appel)
     */
    public static Santa getInstance() {
        if (instance == null) {
            instance = new Santa();
        }
        return instance;
    }

    /**
     * Examine un bâtiment : affiche ses caractéristiques et ses personnages
     *
     * @param building bâtiment examiné
     */
    public void examine(Building building) {
        building.display();
    }

    /**
     * Demande l'entretien d'un bâtiment
     *
     * @param building bâtiment à entretenir
     * @throws MaintenanceImpossibleException si le bâtiment n'est pas sale et vide
     */
    public void requestMaintenance(Building building) throws MaintenanceImpossibleException {
        building.maintain();
    }

    /**
     * Transfère un personnage d'un bâtiment à un autre
     * Si l'arrivée refuse le personnage, il reste dans son bâtiment de départ
     * (on le fait entrer avant de le faire sortir, pour ne jamais le perdre)
     *
     * @param character   personnage à déplacer
     * @param departure   bâtiment où il se trouve
     * @param arrival bâtiment où il va
     * @throws BuildingException si le transfert est impossible
     */
    public void transfer(GameCharacter character, Building departure, Building arrival) throws BuildingException {
        if (!departure.contains(character)) {
            throw new BuildingException(character.getName() + " n'est pas dans " + departure.getName() + ".");
        }
        arrival.welcome(character);
        departure.remove(character);
        character.moveTo(arrival.getName());
    }
}
