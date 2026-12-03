/**
 * Elfe postier : il trie les lettres au bureau de poste
 */
package villageperenoel.modele.personnage;

import villageperenoel.modele.enums.Sexe;

public final class ElfePostier extends Humanoide implements Travailleur {

    /**
     * Constructeur
     *
     * @param nom   nom
     * @param sexe sexe
     * @param age    âge
     */
    public ElfePostier(String nom, Sexe sexe, int age) {
        super(nom, sexe, age);
    }

    @Override
    public String getSon() {
        return "Courrier pour le Père Noël !";
    }

    @Override
    public void travailler() {
        this.faireActivitePropre();
        this.setAuTravail(true);
        System.out.println(this.getNom() + " trie les lettres des enfants.");
    }
}