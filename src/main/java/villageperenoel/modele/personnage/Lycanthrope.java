package villageperenoel.modele.personnage;

import java.util.Random;

import villageperenoel.modele.enums.CategorieAge;
import villageperenoel.modele.enums.Rang;
import villageperenoel.modele.enums.Sexe;
import villageperenoel.modele.enums.TypeHurlement;
import villageperenoel.modele.lycanthrope.Hurlement;
import villageperenoel.modele.lycanthrope.Meute;

/**
 * Lycanthrope (loup-garou)
 * TD3 : créature du village, la plus dangereuse
 * TD4 : il possède une catégorie d'âge, une force, un facteur de domination,
 * un rang, un niveau, un facteur d'impétuosité et une meute (ou il est solitaire)
 */
public class Lycanthrope extends Creature implements EtreFantastique {
    /** 50 : force moyenne pour le lycanthrope du village (le TD3 n'utilise pas la force) */
    private static final int FORCE_PAR_DEFAUT = 50;
    /** 0,3 : caractère plutôt calme (l'impétuosité va de 0 à 1) */
    private static final double IMPETUOSITE_PAR_DEFAUT = 0.3;
    /** 5 % : même le meilleur loup garde un petit risque de quitter la colonie */
    private static final int CHANCE_DEPART_MIN = 5;

    private CategorieAge categorieAge;
    private final int force;
    private int facteurDomination;
    private Rang rang;
    private final double impetuosite;
    private Meute meute;

    /**
     * Constructeur d'un lycanthrope adulte de force moyenne (utilisé par le village)
     *
     * @param nom   nom
     * @param sexe sexe
     * @param age    âge
     */
    public Lycanthrope(String nom, Sexe sexe, int age) {
        this(nom, sexe, age, CategorieAge.ADULTE, FORCE_PAR_DEFAUT, IMPETUOSITE_PAR_DEFAUT);
    }

    /**
     * Constructeur complet : le lycanthrope est solitaire (sans meute ni rang)
     *
     * @param nom        nom
     * @param sexe      sexe
     * @param age         âge
     * @param categorieAge jeune, adulte ou vieux
     * @param force    force
     * @param impetuosite facteur d'impétuosité entre 0 et 1
     */
    public Lycanthrope(String nom, Sexe sexe, int age, CategorieAge categorieAge, int force, double impetuosite) {
        super(nom, sexe, age);
        this.categorieAge = categorieAge;
        this.force = force;
        this.impetuosite = impetuosite;
        this.facteurDomination = 0;
        this.rang = null;
        this.meute = null;
    }

    @Override
    public String getSon() {
        return "Aouuuuuh !";
    }

    /** 5 : le plus dangereux, le sujet dit « en particulier par les lycanthropes » */
    @Override
    public int getDangerosite() {
        return 5;
    }

    @Override
    public void seComporterEnEtreFantastique() {
        this.faireActivitePropre();
        System.out.println(this.getNom() + " hurle à la lune.");
    }

    /**
     * Niveau : critère de qualité subjectif d'un lycanthrope, calculé
     * en fonction de la catégorie d'âge, de la force, du facteur de domination et du rang
     * La domination compte double car c'est une victoire prouvée ; un adulte gagne 10, un vieux 5
     *
     * @return le niveau
     */
    public int getNiveau() {
        int niveau = this.force + 2 * this.facteurDomination;
        if (this.categorieAge == CategorieAge.ADULTE) {
            niveau = niveau + 10;
        } else if (this.categorieAge == CategorieAge.VIEUX) {
            niveau = niveau + 5;
        }
        if (this.rang != null) {
            niveau = niveau + 2 * (Rang.OMEGA.ordinal() - this.rang.ordinal());
        }
        return niveau;
    }

    /**
     * Affiche les caractéristiques du lycanthrope
     */
    public void afficher() {
        System.out.println(this);
    }

    /**
     * Le lycanthrope hurle
     *
     * @param type type de hurlement
     * @return le hurlement émis
     */
    public Hurlement hurler(TypeHurlement type) {
        Hurlement hurlement = new Hurlement(this, type);
        System.out.println("  " + hurlement);
        return hurlement;
    }

    /**
     * Le lycanthrope entend un hurlement, s'il en est capable
     * Il répond à un hurlement d'appartenance par son propre hurlement
     * d'appartenance (cette réponse n'appelle pas d'autre réponse)
     *
     * @param hurlement hurlement entendu
     * @return la réponse, ou null s'il ne répond pas
     */
    public Hurlement entendre(Hurlement hurlement) {
        if (!this.peutEntendre() || hurlement.getEmetteur() == this) {
            return null;
        }
        if (hurlement.getType() == TypeHurlement.APPARTENANCE && this.meute != null) {
            return this.hurler(TypeHurlement.APPARTENANCE);
        }
        return null;
    }

    /**
     * @return vrai si le lycanthrope est en capacité d'entendre (il est vivant)
     */
    public boolean peutEntendre() {
        return this.isVivant();
    }

    /**
     * Le lycanthrope se sépare de sa meute et devient solitaire
     */
    public void quitterMeute() {
        if (this.meute != null) {
            this.meute.retirer(this);
        }
    }

    /**
     * Le lycanthrope se transforme en humain. En fonction de son niveau, il peut
     * quitter sa meute pour toujours (équivalent à sa mort) :
     * plus son niveau est faible, plus il risque de partir
     *
     * @param aleatoire générateur aléatoire
     * @return vrai s'il a quitté la colonie
     */
    public boolean seTransformerEnHumain(Random aleatoire) {
        System.out.println(this.getNom() + " se transforme en humain...");
        int chanceDePartir = Math.max(CHANCE_DEPART_MIN, 50 - this.getNiveau() / 2);
        if (aleatoire.nextInt(100) < chanceDePartir) {
            this.quitterMeute();
            this.mourir();
            System.out.println("  ... et quitte définitivement la colonie.");
            return true;
        }
        System.out.println("  ... puis redevient un loup.");
        return false;
    }

    /**
     * Fait passer le lycanthrope à la catégorie d'âge suivante
     */
    public void vieillir() {
        if (this.categorieAge == CategorieAge.JEUNE) {
            this.categorieAge = CategorieAge.ADULTE;
        } else if (this.categorieAge == CategorieAge.ADULTE) {
            this.categorieAge = CategorieAge.VIEUX;
        }
    }

    /**
     * Augmente le facteur de domination (domination réussie)
     */
    public void augmenterDomination() {
        this.facteurDomination = this.facteurDomination + 1;
    }

    /**
     * Diminue le facteur de domination (soumission ou agression subie)
     */
    public void diminuerDomination() {
        this.facteurDomination = this.facteurDomination - 1;
    }

    /**
     * Remet le facteur de domination à zéro (après une perte de rang)
     */
    public void reinitialiserDomination() {
        this.facteurDomination = 0;
    }

    /**
     * @return vrai si le lycanthrope n'a pas de meute
     */
    public boolean estSolitaire() {
        return this.meute == null;
    }

    public CategorieAge getCategorieAge() { return this.categorieAge; }
    public int getForce() { return this.force; }
    public int getFacteurDomination() { return this.facteurDomination; }
    public Rang getRang() { return this.rang; }
    public double getImpetuosite() { return this.impetuosite; }
    public Meute getMeute() { return this.meute; }

    public void setRang(Rang rang) { this.rang = rang; }
    public void setMeute(Meute meute) { this.meute = meute; }

    @Override
    public String toString() {
        String appartenance = "solitaire";
        if (this.meute != null) {
            appartenance = this.meute.getNom();
        }
        return this.getNom() + " (" + this.getSexe() + ", " + this.categorieAge + ") rang=" + this.rang
                + " force=" + this.force + " domination=" + this.facteurDomination
                + " niveau=" + this.getNiveau() + " [" + appartenance + "]";
    }
}
