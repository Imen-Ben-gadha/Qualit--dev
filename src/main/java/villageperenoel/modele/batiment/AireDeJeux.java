package villageperenoel.modele.batiment;

import villageperenoel.modele.personnage.Divertissant;
import villageperenoel.modele.personnage.EtreFantastique;
import villageperenoel.modele.personnage.Personnage;

/**
 * Aire de jeux : lieu de divertissement ouvert où les êtres fantastiques
 * se comportent librement ; nécessite un entretien fréquent (se salit deux fois plus vite)
 */
public class AireDeJeux extends Batiment {

    /**
     * Constructeur
     *
     * @param nom     nom
     * @param superficie     superficie en m²
     * @param capacite capacité d'accueil
     */
    public AireDeJeux(String nom, double superficie, int capacite) {
        super(nom, superficie, capacite, true);
    }

    @Override
    public boolean peutAccueillir(Personnage personnage) {
        return true;
    }

    @Override
    public void faireActivite(Personnage personnage) {
        if (personnage instanceof Divertissant) {
            Divertissant divertissant = (Divertissant) personnage;
            divertissant.seDivertir();
        } else if (personnage instanceof EtreFantastique) {
            EtreFantastique etre = (EtreFantastique) personnage;
            etre.seComporterEnEtreFantastique();
        }
    }

    @Override
    public boolean estLieuDeDivertissement() {
        return true;
    }

    /**
     * Entretien fréquent : l'aire de jeux se salit deux fois plus vite
     */
    @Override
    public void salir() {
        super.salir();
        super.salir();
    }
}
