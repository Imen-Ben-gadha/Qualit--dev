package santavillage.model.village;

import java.util.ArrayList;

import santavillage.exception.VillageException;
import santavillage.model.building.Building;
import santavillage.model.building.ClockTower;
import santavillage.model.character.MagicComparator;
import santavillage.model.character.GameCharacter;
import santavillage.util.Sorting;

/**
 * Village du Père Noël : des bâtiments sur une superficie limitée
 */
public class Village {
    private final String name;
    private final Santa santa;
    private final double maxArea;
    private final int maxCapacity;
    private final ArrayList<Building> buildings;
    private ClockTower clockTower;
    private final Clock clock;

    /**
     * Constructeur : le village est vide
     *
     * @param name        nom du village
     * @param maxArea     superficie maximale en m²
     * @param maxCapacity nombre maximum de personnages dans le village
     */
    public Village(String name, double maxArea, int maxCapacity) {
        this.name = name;
        this.santa = Santa.getInstance();
        this.maxArea = maxArea;
        this.maxCapacity = maxCapacity;
        this.buildings = new ArrayList<Building>();
        this.clockTower = null;
        this.clock = new Clock();
    }

    /**
     * Construit un bâtiment dans le village
     *
     * @param building bâtiment à construire
     * @throws VillageException s'il n'y a plus de place, si la capacité maximale
     *                          est dépassée ou si le bâtiment est unique et existe déjà
     */
    public void build(Building building) throws VillageException {
        if (this.getOccupiedArea() + building.getArea() > this.maxArea) {
            throw new VillageException("Pas assez de place pour " + building.getName() + ".");
        }
        if (this.getTotalCapacity() + building.getCapacity() > this.maxCapacity) {
            throw new VillageException("La capacité maximale du village serait dépassée.");
        }
        if (building.isUnique()) {
            for (Building existing : this.buildings) {
                if (existing.getClass() == building.getClass()) {
                    throw new VillageException(building.getName() + " existe déjà : il est unique.");
                }
            }
        }
        if (building instanceof ClockTower) {
            this.clockTower = (ClockTower) building;
        }
        this.buildings.add(building);
    }

    /**
     * @return la superficie occupée par les bâtiments
     */
    public double getOccupiedArea() {
        double total = 0;
        for (Building building : this.buildings) {
            total = total + building.getArea();
        }
        return total;
    }

    /**
     * @return la somme des capacités d'accueil des bâtiments
     */
    public int getTotalCapacity() {
        int total = 0;
        for (Building building : this.buildings) {
            total = total + building.getCapacity();
        }
        return total;
    }

    /**
     * @return le nombre de personnages présents dans le village
     */
    public int getCharacterCount() {
        int total = 0;
        for (Building building : this.buildings) {
            total = total + building.getCharacterCount();
        }
        return total;
    }

    /**
     * @return tous les personnages de tous les bâtiments
     */
    public ArrayList<GameCharacter> getCharacters() {
        ArrayList<GameCharacter> all = new ArrayList<GameCharacter>();
        for (Building building : this.buildings) {
            all.addAll(building.getCharacters());
        }
        return all;
    }

    /**
     * Magie de Noël totale, comptabilisée par la tour de l'horloge
     *
     * @return la magie totale (0 s'il n'y a pas de tour de l'horloge)
     */
    public int getTotalMagic() {
        if (this.clockTower == null) {
            return 0;
        }
        return this.clockTower.countMagic(this.buildings);
    }

    /**
     * Cherche le bâtiment où se trouve un personnage
     *
     * @param character personnage cherché
     * @return son bâtiment, ou null s'il n'est nulle part
     */
    public Building findBuilding(GameCharacter character) {
        for (Building building : this.buildings) {
            if (building.contains(character)) {
                return building;
            }
        }
        return null;
    }

    /**
     * Affiche le nombre de personnages présents au village
     */
    public void displayCharacterCount() {
        System.out.println(this.name + " compte " + this.getCharacterCount() + " personnages.");
    }

    /**
     * Affiche les personnages de tous les bâtiments
     */
    public void displayCharacters() {
        for (Building building : this.buildings) {
            if (!building.isEmpty()) {
                building.display();
            }
        }
    }

    /**
     * Affiche les personnages du plus magique au moins magique (tri par insertion)
     */
    public void displayRanking() {
        ArrayList<GameCharacter> ranking = this.getCharacters();
        Sorting.insertionSort(ranking, new MagicComparator());
        for (int i = ranking.size() - 1; i >= 0; i--) {
            System.out.println(ranking.get(i));
        }
    }

    public String getName() { return this.name; }
    public Santa getSanta() { return this.santa; }
    public double getMaxArea() { return this.maxArea; }
    public int getMaxCapacity() { return this.maxCapacity; }
    public ArrayList<Building> getBuildings() { return this.buildings; }
    public ClockTower getClockTower() { return this.clockTower; }
    public Clock getClock() { return this.clock; }

    @Override
    public String toString() {
        return this.name + " : " + this.getOccupiedArea() + "/" + this.maxArea + " m², "
                + this.getCharacterCount() + " personnages, magie totale " + this.getTotalMagic();
    }
}
