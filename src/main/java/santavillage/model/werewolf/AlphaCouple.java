package santavillage.model.werewolf;

import java.util.ArrayList;
import java.util.Random;

import santavillage.model.enums.AgeCategory;
import santavillage.model.enums.Sex;
import santavillage.model.character.Werewolf;

/**
 * Couple α d'une meute : le seul couple légitime, qui a le droit de se reproduire
 */
public class AlphaCouple {
    /** Une portée compte de 1 à 7 louveteaux */
    private static final int MAX_RANGE = 7;
    /** Force des jeunes entre 10 et 39 : plus faibles que les adultes */
    private static final int YOUNG_MIN_STRENGTH = 10;
    private static final int YOUNG_STRENGTH_SPREAD = 30;

    /** Compteur partagé (static) pour donner un nom unique à chaque louveteau */
    private static int youngCounter = 0;

    private final Werewolf male;
    private final Werewolf female;

    /**
     * Constructeur
     *
     * @param male   mâle α
     * @param female femelle α
     */
    public AlphaCouple(Werewolf male, Werewolf female) {
        this.male = male;
        this.female = female;
    }

    /**
     * Reproduction : une portée compte de 1 à 7 jeunes
     *
     * @param random générateur aléatoire
     * @return les jeunes nés (sans meute ni rang pour l'instant)
     */
    public ArrayList<Werewolf> reproduce(Random random) {
        ArrayList<Werewolf> range = new ArrayList<Werewolf>();
        int number = 1 + random.nextInt(MAX_RANGE);
        for (int i = 0; i < number; i++) {
            youngCounter = youngCounter + 1;
            Sex sex = Sex.MALE;
            if (random.nextBoolean()) {
                sex = Sex.FEMALE;
            }
            int strength = YOUNG_MIN_STRENGTH + random.nextInt(YOUNG_STRENGTH_SPREAD);
            range.add(new Werewolf("Louveteau" + youngCounter, sex, 0,
                    AgeCategory.YOUNG, strength, random.nextDouble()));
        }
        System.out.println(this.male.getName() + " et " + this.female.getName()
                + " ont " + number + " louveteau(x) !");
        return range;
    }

    /**
     * @param werewolf lycanthrope cherché
     * @return vrai s'il fait partie du couple
     */
    public boolean contains(Werewolf werewolf) {
        return this.male == werewolf || this.female == werewolf;
    }

    /**
     * Affiche les caractéristiques du couple
     */
    public void display() {
        System.out.println(this);
    }

    public Werewolf getMale() { return this.male; }
    public Werewolf getFemale() { return this.female; }

    @Override
    public String toString() {
        return "Couple α : " + this.male.getName() + " et " + this.female.getName();
    }
}
