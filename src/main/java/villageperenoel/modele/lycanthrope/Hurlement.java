package villageperenoel.modele.lycanthrope;

import villageperenoel.modele.enums.TypeHurlement;
import villageperenoel.modele.personnage.Lycanthrope;

/**
 * Hurlement émis par un lycanthrope (perçu depuis n'importe où)
 */
public class Hurlement {
    private final Lycanthrope emetteur;
    private final TypeHurlement type;

    /**
     * Constructeur
     *
     * @param emetteur lycanthrope qui hurle
     * @param type    type de hurlement
     */
    public Hurlement(Lycanthrope emetteur, TypeHurlement type) {
        this.emetteur = emetteur;
        this.type = type;
    }

    /**
     * Affiche les caractéristiques du hurlement
     */
    public void afficher() {
        System.out.println(this);
    }

    public Lycanthrope getEmetteur() { return this.emetteur; }
    public TypeHurlement getType() { return this.type; }

    @Override
    public String toString() {
        return "Hurlement " + this.type + " de " + this.emetteur.getNom();
    }
}
