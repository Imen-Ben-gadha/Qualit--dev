package villageperenoel.modele.personnage;

import villageperenoel.modele.enums.Sexe;
import villageperenoel.modele.enums.TypePersonnage;

/**
 * Fabrique de personnages (modèle de conception de construction)
 * Le reste du programme crée les personnages sans connaître leurs classes
 */
public final class FabriquePersonnage {

    /**
     * Constructeur privé : classe utilitaire, pas d'instance
     */
    private FabriquePersonnage() {
    }

    /**
     * Crée un personnage du type demandé
     *
     * @param type   type de personnage
     * @param nom   nom
     * @param sexe sexe
     * @param age    âge
     * @return le personnage créé
     */
    public static Personnage creer(TypePersonnage type, String nom, Sexe sexe, int age) {
        switch (type) {
            case LUTIN:
                return new Lutin(nom, sexe, age);
            case ELFE_POSTIER:
                return new ElfePostier(nom, sexe, age);
            case FEE_DE_NOEL:
                return new FeeDeNoel(nom, sexe, age);
            case ENFANT_VISITEUR:
                return new EnfantVisiteur(nom, sexe, age);
            case RENNE:
                return new Renne(nom, sexe, age);
            case LYCANTHROPE:
                return new Lycanthrope(nom, sexe, age);
            case BONHOMME_DE_NEIGE:
                return new BonhommeDeNeige(nom, sexe, age);
            default:
                return new EspritDuNord(nom, sexe, age);
        }
    }
}
