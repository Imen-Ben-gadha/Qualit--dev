package villageperenoel.modele.batiment;

import java.util.ArrayList;

import villageperenoel.modele.personnage.Personnage;
import villageperenoel.modele.village.Horloge;

/**
 * Tour de l'horloge : bâtiment unique ne pouvant accueillir aucun personnage
 * Comptabilise le niveau total de magie de Noël du village et donne l'heure
 */
public class TourHorloge extends Batiment {

    /**
     * Constructeur
     *
     * @param nom nom
     * @param superficie superficie en m²
     */
    public TourHorloge(String nom, double superficie) {
        super(nom, superficie, 0, false);
    }

    @Override
    public boolean peutAccueillir(Personnage personnage) {
        return false;
    }

    @Override
    public void faireActivite(Personnage personnage) {
    }

    @Override
    public boolean estUnique() {
        return true;
    }

    /**
     * Additionne la magie de Noël de tous les personnages vivants du village
     *
     * @param batiments bâtiments du village
     * @return la magie de Noël totale
     */
    public int comptabiliserMagie(ArrayList<Batiment> batiments) {
        int total = 0;
        for (Batiment batiment : batiments) {
            for (Personnage personnage : batiment.getPersonnages()) {
                if (personnage.isVivant()) {
                    total = total + personnage.getMagie();
                }
            }
        }
        return total;
    }

    /**
     * @param horloge horloge du village
     * @return l'heure actuelle
     */
    public String donnerHeure(Horloge horloge) {
        return "Il est " + horloge.getHeure() + ".";
    }
}
