package villageperenoel.modele.batiment;

import villageperenoel.modele.enums.Sexe;
import villageperenoel.modele.personnage.Humanoide;
import villageperenoel.modele.personnage.Personnage;

/**
 * Chalet dortoir non mixte : permet aux humanoïdes d'un seul sexe de se reposer
 */
public class Chalet extends Batiment {
    private final Sexe sexe;

    /**
     * Constructeur
     *
     * @param nom     nom
     * @param superficie     superficie en m²
     * @param capacite capacité d'accueil
     * @param sexe   sexe des personnages acceptés
     */
    public Chalet(String nom, double superficie, int capacite, Sexe sexe) {
        super(nom, superficie, capacite, false);
        this.sexe = sexe;
    }

    @Override
    public boolean peutAccueillir(Personnage personnage) {
        return personnage instanceof Humanoide && personnage.getSexe() == this.sexe;
    }

    @Override
    public void faireActivite(Personnage personnage) {
        personnage.seReposer();
    }

    public Sexe getSexe() { return this.sexe; }
}
