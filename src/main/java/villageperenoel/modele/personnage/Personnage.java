/**
 * Personnage du village du Père Noël
 * Classe abstraite : un personnage est soit un humanoïde, soit une créature
 * Implémente Comparable pour pouvoir trier les personnages selon leur magie de Noël
 *
 * Invariant : la faim, la fatigue et la magie sont toujours entre 0 et MAX
 */
package villageperenoel.modele.personnage;

import villageperenoel.modele.enums.Nourriture;
import villageperenoel.modele.enums.Sexe;

public abstract  class Personnage implements Comparable<Personnage> {
    // Bornes des indicateurs
    public static final int MAX = 100;                  // Valeur maximale de la faim, fatigue et magie
    public static final int MAGIE_DEPART = 50;          // Magie de Noël à la création
    public static final int GAIN_ACTIVITE = 5;          // Magie gagnée à chaque activité propre
    private static final int RECUPERATION_REPOS = 20;   // Fatigue récupérée à chaque repos
    private static final int FATIGUE_ACTIVITE = 5;      // Fatigue causée par une activité propre

    // Caractéristiques
    private final String nom;   // Nom du personnage
    private final Sexe sexe;    // Sexe
    private final int age;      // Âge

    // Indicateurs
    private int faim;      // Faim (0 = rassasié)
    private int fatigue;   // Fatigue (0 = reposé)
    private int magie;     // Magie de Noël

    // États
    private boolean enRepos;     // Se repose
    private boolean auTravail;   // Est en train de travailler
    private boolean bruyant;     // A fait du bruit récemment
    private boolean vivant;      // Est vivant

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
     * Compare deux personnages selon leur magie de Noël (utilisé par le tri)
     *
     * @param autre l'autre personnage
     * @return un nombre négatif, nul ou positif
     */
    @Override
    public int compareTo(Personnage autre) {
        return this.magie - autre.magie;
    }

    /**
     * @param auTravail vrai si le personnage est en train de travailler
     */
    protected void setAuTravail(boolean auTravail) {
        this.auTravail = auTravail;
    }

    // Accesseurs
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
        return this.nom + " (" + this.getClass().getSimpleName() + ", " + this.sexe + ", " + this.age + " ans)"
                + " faim=" + this.faim + " fatigue=" + this.fatigue + " magie=" + this.magie
                + (this.enRepos ? " [repos]" : "");
    }
}