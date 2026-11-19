package villageperenoel;

public class EnfantVisiteur extends Humanoide implements Divertissant {

    public EnfantVisiteur(final String nom, final String sexe, final int age) {
        super(nom, sexe, age);
    }

    @Override
    public String emettreSon() {
        return "bruit";
    }

    @Override
    public void seDivertir() {
        System.out.println(getNom() + " s'amuse.");
        augmenterMagie(5);

    }

    @Override
    public void augmenterMagie(final int valeur) {
        super.augmenterMagie(valeur * 2);
    }

    @Override
    public void diminuerMagie(final int valeur) {
        super.diminuerMagie(valeur);
    }
}