package villageperenoel.modele.batiment;

import java.util.ArrayList;
import java.util.Iterator;

import villageperenoel.exception.BatimentException;
import villageperenoel.exception.BatimentPleinException;
import villageperenoel.exception.EntretienImpossibleException;
import villageperenoel.exception.PersonnageInterditException;
import villageperenoel.modele.enums.Proprete;
import villageperenoel.modele.personnage.EnfantVisiteur;
import villageperenoel.modele.personnage.Personnage;

/**
 * Bâtiment du village (classe abstraite)
 * Chaque sous-classe décide quels personnages elle accepte (peutAccueillir)
 * et ce qu'ils y font automatiquement à chaque tour (faireActivite)
 */
public abstract class Batiment {
    private final String nom;
    private final double superficie;
    private final int capacite;
    private final boolean ouvert;
    private Proprete proprete;
    private final ArrayList<Personnage> personnages;

    /**
     * Constructeur : le bâtiment est propre et vide
     *
     * @param nom     nom du bâtiment
     * @param superficie     superficie en m²
     * @param capacite nombre maximum de personnages
     * @param ouvert     vrai si le bâtiment est ouvert (en extérieur)
     */
    public Batiment(String nom, double superficie, int capacite, boolean ouvert) {
        this.nom = nom;
        this.superficie = superficie;
        this.capacite = capacite;
        this.ouvert = ouvert;
        this.proprete = Proprete.BON;
        this.personnages = new ArrayList<Personnage>();
    }

    /**
     * Indique si un personnage a le droit d'entrer (méthode abstraite)
     *
     * @param personnage personnage qui veut entrer
     * @return vrai s'il a le droit d'entrer
     */
    public abstract boolean peutAccueillir(Personnage personnage);

    /**
     * Activité faite automatiquement par un personnage présent (méthode abstraite)
     *
     * @param personnage personnage présent
     */
    public abstract void faireActivite(Personnage personnage);

    /**
     * Accueille un personnage
     *
     * @param personnage personnage à accueillir
     * @throws PersonnageInterditException si le personnage n'a pas le droit d'entrer
     * @throws BatimentPleinException       si le bâtiment est plein
     * @throws BatimentException           si le personnage est déjà présent
     */
    public void accueillir(Personnage personnage) throws BatimentException {
        if (!personnage.isVivant()) {
            throw new PersonnageInterditException(personnage.getNom() + " n'est plus vivant.");
        }
        if (this.personnages.contains(personnage)) {
            throw new BatimentException(personnage.getNom() + " est déjà dans " + this.nom + ".");
        }
        if (!this.peutAccueillir(personnage)) {
            throw new PersonnageInterditException(personnage.getNom() + " n'a pas le droit d'entrer dans "
                    + this.nom + ".");
        }
        if (this.estPlein()) {
            throw new BatimentPleinException(this.nom + " est plein.");
        }
        this.personnages.add(personnage);
    }

    /**
     * Fait sortir un personnage
     *
     * @param personnage personnage qui sort
     */
    public void retirer(Personnage personnage) {
        this.personnages.remove(personnage);
    }

    /**
     * Fait faire l'activité du bâtiment à tous les personnages présents
     * Les enfants visiteurs se divertissent partout où ils vont
     * Les personnages d'un bâtiment sale perdent un peu de magie
     */
    public void faireActivites() {
        this.retirerMorts();
        for (Personnage personnage : this.personnages) {
            this.faireActivite(personnage);
            if (personnage instanceof EnfantVisiteur && !this.estLieuDeDivertissement()) {
                EnfantVisiteur enfant = (EnfantVisiteur) personnage;
                enfant.seDivertir();
            }
            if (this.proprete == Proprete.MAUVAIS) {
                personnage.diminuerMagie(1);
            }
        }
    }

    /**
     * Retire les personnages morts avec un itérateur
     * (on ne peut pas supprimer un élément dans une boucle for-each)
     *
     * @return le nombre de personnages retirés
     */
    public int retirerMorts() {
        int nombre = 0;
        Iterator<Personnage> iter = this.personnages.iterator();
        while (iter.hasNext()) {
            Personnage personnage = iter.next();
            if (!personnage.isVivant()) {
                iter.remove();
                nombre = nombre + 1;
            }
        }
        return nombre;
    }

    /**
     * Salit le bâtiment d'un cran
     */
    public void salir() {
        if (!this.necessiteEntretien()) {
            return;
        }
        if (this.proprete == Proprete.BON) {
            this.proprete = Proprete.CORRECT;
        } else {
            this.proprete = Proprete.MAUVAIS;
        }
    }

    /**
     * Entretient le bâtiment
     * Précondition : le bâtiment est sale et vide
     *
     * @throws EntretienImpossibleException si le bâtiment n'est pas sale ou pas vide
     */
    public void entretenir() throws EntretienImpossibleException {
        if (!this.necessiteEntretien()) {
            throw new EntretienImpossibleException(this.nom + " n'a pas besoin d'entretien.");
        }
        if (this.proprete != Proprete.MAUVAIS) {
            throw new EntretienImpossibleException(this.nom + " n'est pas sale.");
        }
        if (!this.estVide()) {
            throw new EntretienImpossibleException(this.nom + " doit être vide pour être entretenu.");
        }
        this.proprete = Proprete.BON;
    }

    /**
     * Affiche les caractéristiques du bâtiment et celles de ses personnages
     */
    public void afficher() {
        System.out.println(this);
        if (this.personnages.isEmpty()) {
            System.out.println("   (personne)");
        }
        for (Personnage personnage : this.personnages) {
            System.out.println("   - " + personnage);
        }
    }

    /**
     * @return vrai si le bâtiment se salit (redéfinie par la réserve)
     */
    public boolean necessiteEntretien() {
        return true;
    }

    /**
     * @return vrai si c'est un lieu de divertissement (redéfinie)
     */
    public boolean estLieuDeDivertissement() {
        return false;
    }

    /**
     * @return vrai si le bâtiment ne peut exister qu'une fois (redéfinie)
     */
    public boolean estUnique() {
        return false;
    }

    /**
     * @param personnage personnage cherché
     * @return vrai s'il est dans le bâtiment
     */
    public boolean contient(Personnage personnage) {
        return this.personnages.contains(personnage);
    }

    /**
     * @return vrai si le bâtiment a atteint sa capacité d'accueil
     */
    public boolean estPlein() {
        return this.personnages.size() >= this.capacite;
    }

    /**
     * @return vrai si aucun personnage n'est présent
     */
    public boolean estVide() {
        return this.personnages.isEmpty();
    }

    /**
     * @return vrai si le bâtiment est fermé (intérieur)
     */
    public boolean estInterieur() {
        return !this.ouvert;
    }

    public String getNom() { return this.nom; }
    public double getSuperficie() { return this.superficie; }
    public int getCapacite() { return this.capacite; }
    public boolean isOuvert() { return this.ouvert; }
    public Proprete getProprete() { return this.proprete; }
    public int getNombrePersonnages() { return this.personnages.size(); }
    public ArrayList<Personnage> getPersonnages() { return this.personnages; }

    @Override
    public String toString() {
        String type = "fermé";
        if (this.ouvert) {
            type = "ouvert";
        }
        return this.nom + " [" + this.getClass().getSimpleName() + "] " + this.superficie + " m², "
                + type + ", propreté " + this.proprete + ", "
                + this.personnages.size() + "/" + this.capacite + " personnages";
    }
}
