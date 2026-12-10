package santavillage.model.character;

import santavillage.model.enums.Sex;

/**
 * Enfant visiteur : il se divertit partout où il va
 * et sa magie de Noël compte double
 */
public class VisitingChild extends Humanoid implements Entertainer {

    /**
     * Constructeur
     *
     * @param name   nom
     * @param sex sexe
     * @param age    âge
     */
    public VisitingChild(String name, Sex sex, int age) {
        super(name, sex, age);
    }

    @Override
    public String getSound() {
        return "Youpiii !";
    }

    @Override
    public void haveFun() {
        this.doOwnActivity();
        System.out.println(this.getName() + " s'amuse.");
    }

    /**
     * Redéfinition (polymorphisme d'héritage) : la magie gagnée compte double
     *
     * @param value quantité ajoutée
     */
    @Override
    public void increaseMagic(int value) {
        super.increaseMagic(value * 2);
    }
}
