package villageperenoel.modele.enums;

/**
 * Rang de domination dans une meute, du plus haut (ALPHA) au plus bas (OMEGA)
 * L'ordre de déclaration sert à comparer les rangs (ordre lexicographique grec)
 */
public enum Rang {
    ALPHA("α"),
    BETA("β"),
    GAMMA("γ"),
    DELTA("δ"),
    EPSILON("ε"),
    ZETA("ζ"),
    ETA("η"),
    THETA("θ"),
    OMEGA("ω");

    private final String symbole;

    /**
     * Constructeur avec la lettre grecque
     *
     * @param symbole lettre grecque du rang
     */
    Rang(String symbole) {
        this.symbole = symbole;
    }

    /**
     * Rang juste en dessous. On ne devient pas ω en perdant un rang :
     * ω est déclaré à part (souffre-douleur de la meute).
     *
     * @return le rang inférieur
     */
    public Rang inferieur() {
        int next = this.ordinal() + 1;
        if (next >= OMEGA.ordinal()) {
            return this;
        }
        return Rang.values()[next];
    }

    /**
     * @param autre autre rang
     * @return vrai si ce rang est plus haut que l'autre (ALPHA est le plus haut)
     */
    public boolean estPlusHautQue(Rang autre) {
        return autre == null || this.ordinal() < autre.ordinal();
    }

    @Override
    public String toString() {
        return this.symbole;
    }
}
