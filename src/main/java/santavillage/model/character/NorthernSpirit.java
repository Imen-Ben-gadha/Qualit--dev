package santavillage.model.character;

import santavillage.model.enums.Sex;

/**
 * Esprit du Nord : créature fantastique des aurores boréales
 */
public class NorthernSpirit extends Creature implements FantasticBeing {

    /**
     * Constructeur
     *
     * @param name   nom
     * @param sex sexe
     * @param age    âge
     */
    public NorthernSpirit(String name, Sex sex, int age) {
        super(name, sex, age);
    }

    @Override
    public String getSound() {
        return "Ouuuuu...";
    }

    /** 3 : esprit puissant, mais moins dangereux qu'un lycanthrope */
    @Override
    public int getDangerLevel() {
        return 3;
    }

    @Override
    public void behaveAsFantasticBeing() {
        this.doOwnActivity();
        System.out.println(this.getName() + " danse dans les aurores boréales.");
    }
}
