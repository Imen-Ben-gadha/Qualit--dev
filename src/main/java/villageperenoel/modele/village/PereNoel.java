package villageperenoel.modele.village;

import villageperenoel.exception.BatimentException;
import villageperenoel.exception.EntretienImpossibleException;
import villageperenoel.modele.batiment.Batiment;
import villageperenoel.modele.personnage.Personnage;

/**
 * Le Père Noël : il n'y en a qu'un seul (modèle de conception Singleton)
 * Le constructeur est privé : on récupère l'unique instance avec PereNoel.getInstance()
 * Il ne possède pas de caractéristique
 */
public final class PereNoel {
    private static PereNoel instance = null;

    /**
     * Constructeur privé : personne d'autre ne peut créer un Père Noël
     */
    private PereNoel() {
    }

    /**
     * @return l'unique Père Noël (créé au premier appel)
     */
    public static PereNoel getInstance() {
        if (instance == null) {
            instance = new PereNoel();
        }
        return instance;
    }

    /**
     * Examine un bâtiment : affiche ses caractéristiques et ses personnages
     *
     * @param batiment bâtiment examiné
     */
    public void examiner(Batiment batiment) {
        batiment.afficher();
    }

    /**
     * Demande l'entretien d'un bâtiment
     *
     * @param batiment bâtiment à entretenir
     * @throws EntretienImpossibleException si le bâtiment n'est pas sale et vide
     */
    public void demanderEntretien(Batiment batiment) throws EntretienImpossibleException {
        batiment.entretenir();
    }

    /**
     * Transfère un personnage d'un bâtiment à un autre
     * Si l'arrivée refuse le personnage, il reste dans son bâtiment de départ
     * (on le fait entrer avant de le faire sortir, pour ne jamais le perdre)
     *
     * @param personnage   personnage à déplacer
     * @param depart   bâtiment où il se trouve
     * @param arrivee bâtiment où il va
     * @throws BatimentException si le transfert est impossible
     */
    public void transferer(Personnage personnage, Batiment depart, Batiment arrivee) throws BatimentException {
        if (!depart.contient(personnage)) {
            throw new BatimentException(personnage.getNom() + " n'est pas dans " + depart.getNom() + ".");
        }
        arrivee.accueillir(personnage);
        depart.retirer(personnage);
        personnage.seDeplacer(arrivee.getNom());
    }
}
