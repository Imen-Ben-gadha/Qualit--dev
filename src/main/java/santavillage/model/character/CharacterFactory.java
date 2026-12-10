package santavillage.model.character;

import santavillage.model.enums.Sex;
import santavillage.model.enums.CharacterType;

/**
 * Fabrique de personnages (modèle de conception de construction)
 * Le reste du programme crée les personnages sans connaître leurs classes
 */
public final class CharacterFactory {

    /**
     * Constructeur privé : classe utilitaire, pas d'instance
     */
    private CharacterFactory() {
    }

    /**
     * Crée un personnage du type demandé
     *
     * @param type   type de personnage
     * @param name   nom
     * @param sex sexe
     * @param age    âge
     * @return le personnage créé
     */
    public static GameCharacter create(CharacterType type, String name, Sex sex, int age) {
        switch (type) {
            case ELF:
                return new Elf(name, sex, age);
            case POSTAL_ELF:
                return new PostalElf(name, sex, age);
            case CHRISTMAS_FAIRY:
                return new ChristmasFairy(name, sex, age);
            case VISITING_CHILD:
                return new VisitingChild(name, sex, age);
            case REINDEER:
                return new Reindeer(name, sex, age);
            case WEREWOLF:
                return new Werewolf(name, sex, age);
            case SNOWMAN:
                return new Snowman(name, sex, age);
            default:
                return new NorthernSpirit(name, sex, age);
        }
    }
}
