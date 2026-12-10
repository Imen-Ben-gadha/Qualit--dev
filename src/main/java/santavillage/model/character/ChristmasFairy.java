package santavillage.model.character;

import santavillage.model.enums.Sex;

/**
 * Fée de Noël : elle travaille à l'atelier et se comporte en être fantastique
 */
public class ChristmasFairy extends Humanoid implements Worker, FantasticBeing {

    /**
     * Constructeur
     *
     * @param name   nom
     * @param sex sexe
     * @param age    âge
     */
    public ChristmasFairy(String name, Sex sex, int age) {
        super(name, sex, age);
    }

    @Override
    public String getSound() {
        return "Bling bling !";
    }

    @Override
    public void work() {
        this.doOwnActivity();
        this.setAtWork(true);
        System.out.println(this.getName() + " ensorcelle des jouets.");
    }

    @Override
    public void behaveAsFantasticBeing() {
        this.doOwnActivity();
        System.out.println(this.getName() + " virevolte dans les paillettes.");
    }
}
