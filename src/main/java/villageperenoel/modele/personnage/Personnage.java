package villageperenoel.modele.personnage;

import villageperenoel.modele.enums.Nourriture;
import villageperenoel.modele.enums.Sexe;

/**
 * Personnage du village du Père Noël
 * Classe abstraite : un personnage est soit un humanoïde, soit une créature
 * Scellée (sealed) : seules Humanoide et Creature ont le droit d'en hériter, comme le veut le sujet
 *
 * Invariant : la faim, la fatigue et la magie sont toujours entre 0 et MAX
 */
public abstract sealed class Personnage permits Humanoide, Creature {
    /** Échelle de 0 à 100 : les indicateurs se lisent comme des pourcentages */
    public static final int MAX = 100;
    /** 50 : à égale distance de la victoire (80 %) et de la défaite (20 %) */
    public static final int MAGIE_DEPART = 50;
    /** 5 : il faut une dizaine d'activités pour atteindre le maximum */
    public static final int GAIN_ACTIVITE = 5;
    /** 20 : un repos compense la fatigue de 4 activités */
    private static final int RECUPERATION_REPOS = 20;
    /** 5 : une activité fatigue autant qu'elle rapporte de magie */
    private static final int FATIGUE_ACTIVITE = 5;

    private final String nom;
    private final Sexe sexe;
    private final int age;

    private int faim;
    private int fatigue;
    private int magie;

    private boolean enRepos;
    private boolean auTravail;
    private boolean bruyant;
    private boolean vivant;

    /**
     * Constructeur : le personnage est rassasié, reposé et vivant
     *
     * @param nom   nom du personnage
     * @param sexe sexe du personnage
     * @param age    âge du personnage
     */
    public Personnage(String nom, Sexe sexe, int age) {
        this.nom = nom;
        this.sexe = sexe;
        this.age = age;
        this.faim = 0;
        this.fatigue = 0;
        this.magie = MAGIE_DEPART;
        this.enRepos = false;
        this.auTravail = false;
        this.bruyant = false;
        this.vivant = true;
    }

    /**
     * Son propre à chaque type de personnage (méthode abstraite)
     *
     * @return le son du personnage
     */
    public abstract String getSon();

    /**
     * Le personnage émet un son : il devient bruyant
     */
    public void emettreSon() {
        this.bruyant = true;
        System.out.println(this.nom + " : " + this.getSon());
    }

    /**
     * Le personnage n'est plus bruyant
     */
    public void calmer() {
        this.bruyant = false;
    }

    /**
     * Le personnage se déplace vers un lieu
     *
     * @param lieu nom du lieu
     */
    public void seDeplacer(String lieu) {
        this.seMettreEnActivite();
        System.out.println(this.nom + " se rend à " + lieu + ".");
    }

    /**
     * Le personnage se restaure, seulement s'il ne se repose pas
     *
     * @param nourriture nourriture mangée
     * @return vrai si le personnage a mangé, faux sinon
     */
    public boolean seRestaurer(Nourriture nourriture) {
        if (this.enRepos) {
            return false;
        }
        this.faim = Math.max(0, this.faim - nourriture.getValeurNutritive());
        return true;
    }

    /**
     * Le personnage se repose : sa fatigue baisse
     */
    public void seReposer() {
        this.enRepos = true;
        this.auTravail = false;
        this.fatigue = Math.max(0, this.fatigue - RECUPERATION_REPOS);
    }

    /**
     * Le personnage se met en activité (il ne se repose plus)
     */
    public void seMettreEnActivite() {
        this.enRepos = false;
        this.auTravail = false;
    }

    /**
     * Activité propre au personnage (travailler, se divertir, etc.)
     * Elle fatigue un peu et augmente la magie de Noël
     */
    protected void faireActivitePropre() {
        this.seMettreEnActivite();
        this.augmenterFatigue(FATIGUE_ACTIVITE);
        this.augmenterMagie(GAIN_ACTIVITE);
    }

    /**
     * Augmente la magie de Noël (sans dépasser MAX)
     * Précondition : valeur >= 0
     *
     * @param valeur quantité ajoutée
     */
    public void augmenterMagie(int valeur) {
        this.magie = Math.min(MAX, this.magie + valeur);
    }

    /**
     * Diminue la magie de Noël (sans descendre sous 0)
     * Précondition : valeur >= 0
     *
     * @param valeur quantité retirée
     */
    public void diminuerMagie(int valeur) {
        this.magie = Math.max(0, this.magie - valeur);
    }

    /**
     * Augmente la faim (sans dépasser MAX)
     *
     * @param valeur quantité ajoutée
     */
    public void augmenterFaim(int valeur) {
        this.faim = Math.min(MAX, this.faim + valeur);
    }

    /**
     * Augmente la fatigue (sans dépasser MAX)
     *
     * @param valeur quantité ajoutée
     */
    public void augmenterFatigue(int valeur) {
        this.fatigue = Math.min(MAX, this.fatigue + valeur);
    }

    /**
     * Le personnage meurt (dévoré, fondu, parti...)
     */
    public void mourir() {
        this.vivant = false;
    }

    /**
     * @param auTravail vrai si le personnage est en train de travailler
     */
    protected void setAuTravail(boolean auTravail) {
        this.auTravail = auTravail;
    }

    public String getNom() { return this.nom; }
    public Sexe getSexe() { return this.sexe; }
    public int getAge() { return this.age; }
    public int getFaim() { return this.faim; }
    public int getFatigue() { return this.fatigue; }
    public int getMagie() { return this.magie; }
    public boolean isEnRepos() { return this.enRepos; }
    public boolean isAuTravail() { return this.auTravail; }
    public boolean isBruyant() { return this.bruyant; }
    public boolean isVivant() { return this.vivant; }

    @Override
    public String toString() {
        String texte = this.nom + " (" + this.getClass().getSimpleName() + ", " + this.sexe + ", " + this.age
                + " ans) faim=" + this.faim + " fatigue=" + this.fatigue + " magie=" + this.magie;
        if (this.enRepos) {
            texte = texte + " [repos]";
        }
        return texte;
    }
}
