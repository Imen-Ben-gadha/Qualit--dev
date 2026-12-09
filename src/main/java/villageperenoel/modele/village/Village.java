package villageperenoel.modele.village;

import java.util.ArrayList;

import villageperenoel.exception.VillageException;
import villageperenoel.modele.batiment.Batiment;
import villageperenoel.modele.batiment.TourHorloge;
import villageperenoel.modele.personnage.ComparateurMagie;
import villageperenoel.modele.personnage.Personnage;
import villageperenoel.outils.Tri;

/**
 * Village du Père Noël : des bâtiments sur une superficie limitée
 */
public class Village {
    private final String nom;
    private final PereNoel pereNoel;
    private final double superficieMax;
    private final int capaciteMax;
    private final ArrayList<Batiment> batiments;
    private TourHorloge tourHorloge;
    private final Horloge horloge;

    /**
     * Constructeur : le village est vide
     *
     * @param nom        nom du village
     * @param superficieMax     superficie maximale en m²
     * @param capaciteMax nombre maximum de personnages dans le village
     */
    public Village(String nom, double superficieMax, int capaciteMax) {
        this.nom = nom;
        this.pereNoel = PereNoel.getInstance();
        this.superficieMax = superficieMax;
        this.capaciteMax = capaciteMax;
        this.batiments = new ArrayList<Batiment>();
        this.tourHorloge = null;
        this.horloge = new Horloge();
    }

    /**
     * Construit un bâtiment dans le village
     *
     * @param batiment bâtiment à construire
     * @throws VillageException s'il n'y a plus de place, si la capacité maximale
     *                          est dépassée ou si le bâtiment est unique et existe déjà
     */
    public void construire(Batiment batiment) throws VillageException {
        if (this.getSuperficieOccupee() + batiment.getSuperficie() > this.superficieMax) {
            throw new VillageException("Pas assez de place pour " + batiment.getNom() + ".");
        }
        if (this.getCapaciteTotale() + batiment.getCapacite() > this.capaciteMax) {
            throw new VillageException("La capacité maximale du village serait dépassée.");
        }
        if (batiment.estUnique()) {
            for (Batiment existant : this.batiments) {
                if (existant.getClass() == batiment.getClass()) {
                    throw new VillageException(batiment.getNom() + " existe déjà : il est unique.");
                }
            }
        }
        if (batiment instanceof TourHorloge) {
            this.tourHorloge = (TourHorloge) batiment;
        }
        this.batiments.add(batiment);
    }

    /**
     * @return la superficie occupée par les bâtiments
     */
    public double getSuperficieOccupee() {
        double total = 0;
        for (Batiment batiment : this.batiments) {
            total = total + batiment.getSuperficie();
        }
        return total;
    }

    /**
     * @return la somme des capacités d'accueil des bâtiments
     */
    public int getCapaciteTotale() {
        int total = 0;
        for (Batiment batiment : this.batiments) {
            total = total + batiment.getCapacite();
        }
        return total;
    }

    /**
     * @return le nombre de personnages présents dans le village
     */
    public int getNombrePersonnages() {
        int total = 0;
        for (Batiment batiment : this.batiments) {
            total = total + batiment.getNombrePersonnages();
        }
        return total;
    }

    /**
     * @return tous les personnages de tous les bâtiments
     */
    public ArrayList<Personnage> getPersonnages() {
        ArrayList<Personnage> tous = new ArrayList<Personnage>();
        for (Batiment batiment : this.batiments) {
            tous.addAll(batiment.getPersonnages());
        }
        return tous;
    }

    /**
     * Magie de Noël totale, comptabilisée par la tour de l'horloge
     *
     * @return la magie totale (0 s'il n'y a pas de tour de l'horloge)
     */
    public int getMagieTotale() {
        if (this.tourHorloge == null) {
            return 0;
        }
        return this.tourHorloge.comptabiliserMagie(this.batiments);
    }

    /**
     * Cherche le bâtiment où se trouve un personnage
     *
     * @param personnage personnage cherché
     * @return son bâtiment, ou null s'il n'est nulle part
     */
    public Batiment trouverBatiment(Personnage personnage) {
        for (Batiment batiment : this.batiments) {
            if (batiment.contient(personnage)) {
                return batiment;
            }
        }
        return null;
    }

    /**
     * Affiche le nombre de personnages présents au village
     */
    public void afficherNombrePersonnages() {
        System.out.println(this.nom + " compte " + this.getNombrePersonnages() + " personnages.");
    }

    /**
     * Affiche les personnages de tous les bâtiments
     */
    public void afficherPersonnages() {
        for (Batiment batiment : this.batiments) {
            if (!batiment.estVide()) {
                batiment.afficher();
            }
        }
    }

    /**
     * Affiche les personnages du plus magique au moins magique (tri par insertion)
     */
    public void afficherClassement() {
        ArrayList<Personnage> classement = this.getPersonnages();
        Tri.triParInsertion(classement, new ComparateurMagie());
        for (int i = classement.size() - 1; i >= 0; i--) {
            System.out.println(classement.get(i));
        }
    }

    public String getNom() { return this.nom; }
    public PereNoel getPereNoel() { return this.pereNoel; }
    public double getSuperficieMax() { return this.superficieMax; }
    public int getCapaciteMax() { return this.capaciteMax; }
    public ArrayList<Batiment> getBatiments() { return this.batiments; }
    public TourHorloge getTourHorloge() { return this.tourHorloge; }
    public Horloge getHorloge() { return this.horloge; }

    @Override
    public String toString() {
        return this.nom + " : " + this.getSuperficieOccupee() + "/" + this.superficieMax + " m², "
                + this.getNombrePersonnages() + " personnages, magie totale " + this.getMagieTotale();
    }
}
