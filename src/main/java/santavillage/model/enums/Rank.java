package santavillage.model.enums;

/**
 * Rang de domination dans une meute, du plus haut (ALPHA) au plus bas (OMEGA)
 * L'ordre de déclaration sert à comparer les rangs (ordre lexicographique grec)
 */
public enum Rank {
    ALPHA("α"),
    BETA("β"),
    GAMMA("γ"),
    DELTA("δ"),
    EPSILON("ε"),
    ZETA("ζ"),
    ETA("η"),
    THETA("θ"),
    OMEGA("ω");

    private final String symbol;

    /**
     * Constructeur avec la lettre grecque
     *
     * @param symbol lettre grecque du rang
     */
    Rank(String symbol) {
        this.symbol = symbol;
    }

    /**
     * Rang juste en dessous. On ne devient pas ω en perdant un rang :
     * ω est déclaré à part (souffre-douleur de la meute).
     *
     * @return le rang inférieur
     */
    public Rank lower() {
        int next = this.ordinal() + 1;
        if (next >= OMEGA.ordinal()) {
            return this;
        }
        return Rank.values()[next];
    }

    /**
     * @param other autre rang
     * @return vrai si ce rang est plus haut que l'autre (ALPHA est le plus haut)
     */
    public boolean isHigherThan(Rank other) {
        return other == null || this.ordinal() < other.ordinal();
    }

    @Override
    public String toString() {
        return this.symbol;
    }
}
