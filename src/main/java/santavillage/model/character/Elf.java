package santavillage.model.character;

import java.util.ArrayList;

import santavillage.model.enums.Prank;
import santavillage.model.enums.Sex;

/**
 * Lutin : il travaille, se divertit, se comporte en être fantastique
 * et peut devenir temporairement un lutin farceur
 * Farceur est un booléen car la transformation est temporaire (un objet ne change pas de classe)
 */
public class Elf extends Humanoid implements Worker, Entertainer, FantasticBeing {
    /** 2 : le sujet dit que les farces font varier la magie « légèrement », donc moins qu'une activité (5) */
    public static final int PRANK_EFFECT = 2;

    private boolean prankster;

    /**
     * Constructeur
     *
     * @param name   nom
     * @param sex sexe
     * @param age    âge
     */
    public Elf(String name, Sex sex, int age) {
        super(name, sex, age);
        this.prankster = false;
    }

    @Override
    public String getSound() {
        if (this.prankster) {
            return "Hi hi hi !";
        }
        return "Au travail !";
    }

    @Override
    public void work() {
        this.doOwnActivity();
        this.setAtWork(true);
        System.out.println(this.getName() + " fabrique des jouets.");
    }

    @Override
    public void haveFun() {
        this.doOwnActivity();
        System.out.println(this.getName() + " joue avec les jouets ratés.");
    }

    @Override
    public void behaveAsFantasticBeing() {
        this.doOwnActivity();
        System.out.println(this.getName() + " fait scintiller ses grelots.");
    }

    /**
     * Le lutin se transforme temporairement en lutin farceur
     */
    public void becomePrankster() {
        this.prankster = true;
    }

    /**
     * Le lutin farceur redevient sage
     */
    public void behaveAgain() {
        this.prankster = false;
    }

    /**
     * @return vrai si le lutin est farceur
     */
    public boolean isPrankster() {
        return this.prankster;
    }

    /**
     * Fait une farce : la magie des humanoïdes qui ne travaillent pas
     * augmente légèrement, celle des créatures baisse légèrement
     * Précondition : le lutin est farceur
     *
     * @param prank     farce réalisée
     * @param witnesses personnages qui voient la farce
     */
    public void playPrank(Prank prank, ArrayList<GameCharacter> witnesses) {
        System.out.println(this.getName() + " fait une farce : " + prank);
        for (GameCharacter witness : witnesses) {
            if (witness != this) {
                if (witness instanceof Creature) {
                    witness.decreaseMagic(PRANK_EFFECT);
                } else if (!witness.isAtWork()) {
                    witness.increaseMagic(PRANK_EFFECT);
                }
            }
        }
    }
}
