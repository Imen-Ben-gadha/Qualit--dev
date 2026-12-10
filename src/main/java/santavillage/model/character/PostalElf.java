package santavillage.model.character;

import santavillage.model.enums.Sex;

/**
 * Elfe postier : il trie les lettres au bureau de poste
 */
public class PostalElf extends Humanoid implements Worker {

    /**
     * Constructeur
     *
     * @param name   nom
     * @param sex sexe
     * @param age    âge
     */
    public PostalElf(String name, Sex sex, int age) {
        super(name, sex, age);
    }

    @Override
    public String getSound() {
        return "Courrier pour le Père Noël !";
    }

    @Override
    public void work() {
        this.doOwnActivity();
        this.setAtWork(true);
        System.out.println(this.getName() + " trie les lettres des enfants.");
    }
}
