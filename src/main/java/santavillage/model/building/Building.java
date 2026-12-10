package santavillage.model.building;

import java.util.ArrayList;
import java.util.Iterator;

import santavillage.exception.BuildingException;
import santavillage.exception.BuildingFullException;
import santavillage.exception.MaintenanceImpossibleException;
import santavillage.exception.ForbiddenCharacterException;
import santavillage.model.enums.Cleanliness;
import santavillage.model.character.VisitingChild;
import santavillage.model.character.GameCharacter;

/**
 * Bâtiment du village (classe abstraite)
 * Chaque sous-classe décide quels personnages elle accepte (canWelcome)
 * et ce qu'ils y font automatiquement à chaque tour (doActivity)
 */
public abstract class Building {
    private final String name;
    private final double area;
    private final int capacity;
    private final boolean open;
    private Cleanliness cleanliness;
    private final ArrayList<GameCharacter> characters;

    /**
     * Constructeur : le bâtiment est propre et vide
     *
     * @param name     nom du bâtiment
     * @param area     superficie en m²
     * @param capacity nombre maximum de personnages
     * @param open     vrai si le bâtiment est ouvert (en extérieur)
     */
    public Building(String name, double area, int capacity, boolean open) {
        this.name = name;
        this.area = area;
        this.capacity = capacity;
        this.open = open;
        this.cleanliness = Cleanliness.GOOD;
        this.characters = new ArrayList<GameCharacter>();
    }

    /**
     * Indique si un personnage a le droit d'entrer (méthode abstraite)
     *
     * @param character personnage qui veut entrer
     * @return vrai s'il a le droit d'entrer
     */
    public abstract boolean canWelcome(GameCharacter character);

    /**
     * Activité faite automatiquement par un personnage présent (méthode abstraite)
     *
     * @param character personnage présent
     */
    public abstract void doActivity(GameCharacter character);

    /**
     * Accueille un personnage
     *
     * @param character personnage à accueillir
     * @throws ForbiddenCharacterException si le personnage n'a pas le droit d'entrer
     * @throws BuildingFullException       si le bâtiment est plein
     * @throws BuildingException           si le personnage est déjà présent
     */
    public void welcome(GameCharacter character) throws BuildingException {
        if (!character.isAlive()) {
            throw new ForbiddenCharacterException(character.getName() + " n'est plus vivant.");
        }
        if (this.characters.contains(character)) {
            throw new BuildingException(character.getName() + " est déjà dans " + this.name + ".");
        }
        if (!this.canWelcome(character)) {
            throw new ForbiddenCharacterException(character.getName() + " n'a pas le droit d'entrer dans "
                    + this.name + ".");
        }
        if (this.isFull()) {
            throw new BuildingFullException(this.name + " est plein.");
        }
        this.characters.add(character);
    }

    /**
     * Fait sortir un personnage
     *
     * @param character personnage qui sort
     */
    public void remove(GameCharacter character) {
        this.characters.remove(character);
    }

    /**
     * Fait faire l'activité du bâtiment à tous les personnages présents
     * Les enfants visiteurs se divertissent partout où ils vont
     * Les personnages d'un bâtiment sale perdent un peu de magie
     */
    public void doActivities() {
        this.removeDead();
        for (GameCharacter character : this.characters) {
            this.doActivity(character);
            if (character instanceof VisitingChild && !this.isEntertainmentPlace()) {
                VisitingChild child = (VisitingChild) character;
                child.haveFun();
            }
            if (this.cleanliness == Cleanliness.BAD) {
                character.decreaseMagic(1);
            }
        }
    }

    /**
     * Retire les personnages morts avec un itérateur
     * (on ne peut pas supprimer un élément dans une boucle for-each)
     *
     * @return le nombre de personnages retirés
     */
    public int removeDead() {
        int number = 0;
        Iterator<GameCharacter> iter = this.characters.iterator();
        while (iter.hasNext()) {
            GameCharacter character = iter.next();
            if (!character.isAlive()) {
                iter.remove();
                number = number + 1;
            }
        }
        return number;
    }

    /**
     * Salit le bâtiment d'un cran
     */
    public void dirty() {
        if (!this.needsMaintenance()) {
            return;
        }
        if (this.cleanliness == Cleanliness.GOOD) {
            this.cleanliness = Cleanliness.FAIR;
        } else {
            this.cleanliness = Cleanliness.BAD;
        }
    }

    /**
     * Entretient le bâtiment
     * Précondition : le bâtiment est sale et vide
     *
     * @throws MaintenanceImpossibleException si le bâtiment n'est pas sale ou pas vide
     */
    public void maintain() throws MaintenanceImpossibleException {
        if (!this.needsMaintenance()) {
            throw new MaintenanceImpossibleException(this.name + " n'a pas besoin d'entretien.");
        }
        if (this.cleanliness != Cleanliness.BAD) {
            throw new MaintenanceImpossibleException(this.name + " n'est pas sale.");
        }
        if (!this.isEmpty()) {
            throw new MaintenanceImpossibleException(this.name + " doit être vide pour être entretenu.");
        }
        this.cleanliness = Cleanliness.GOOD;
    }

    /**
     * Affiche les caractéristiques du bâtiment et celles de ses personnages
     */
    public void display() {
        System.out.println(this);
        if (this.characters.isEmpty()) {
            System.out.println("   (personne)");
        }
        for (GameCharacter character : this.characters) {
            System.out.println("   - " + character);
        }
    }

    /**
     * @return vrai si le bâtiment se salit (redéfinie par la réserve)
     */
    public boolean needsMaintenance() {
        return true;
    }

    /**
     * @return vrai si c'est un lieu de divertissement (redéfinie)
     */
    public boolean isEntertainmentPlace() {
        return false;
    }

    /**
     * @return vrai si le bâtiment ne peut exister qu'une fois (redéfinie)
     */
    public boolean isUnique() {
        return false;
    }

    /**
     * @param character personnage cherché
     * @return vrai s'il est dans le bâtiment
     */
    public boolean contains(GameCharacter character) {
        return this.characters.contains(character);
    }

    /**
     * @return vrai si le bâtiment a atteint sa capacité d'accueil
     */
    public boolean isFull() {
        return this.characters.size() >= this.capacity;
    }

    /**
     * @return vrai si aucun personnage n'est présent
     */
    public boolean isEmpty() {
        return this.characters.isEmpty();
    }

    /**
     * @return vrai si le bâtiment est fermé (intérieur)
     */
    public boolean isIndoor() {
        return !this.open;
    }

    public String getName() { return this.name; }
    public double getArea() { return this.area; }
    public int getCapacity() { return this.capacity; }
    public boolean isOpen() { return this.open; }
    public Cleanliness getCleanliness() { return this.cleanliness; }
    public int getCharacterCount() { return this.characters.size(); }
    public ArrayList<GameCharacter> getCharacters() { return this.characters; }

    @Override
    public String toString() {
        String type = "fermé";
        if (this.open) {
            type = "ouvert";
        }
        return this.name + " [" + this.getClass().getSimpleName() + "] " + this.area + " m², "
                + type + ", propreté " + this.cleanliness + ", "
                + this.characters.size() + "/" + this.capacity + " personnages";
    }
}
