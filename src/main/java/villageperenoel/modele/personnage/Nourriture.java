package villageperenoel.modele.personnage;

public class Nourriture {
    private final String nom;
    private final int valeurNutritive;

    public Nourriture(final String nom, final int valeurNutritive) {
        this.nom = nom;
        this.valeurNutritive = valeurNutritive;
    }

    public String getNom() {
        return nom;
    }

    public int getValeurNutritive() {
        return valeurNutritive;
    }

    @Override
    public String toString() {
        return nom;
    }
}
