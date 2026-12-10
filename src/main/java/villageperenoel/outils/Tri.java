package villageperenoel.outils;

import java.util.ArrayList;
import java.util.Comparator;

/**
 * Algorithme de tri
 * Tri par insertion : simple, stable, et assez rapide pour quelques dizaines de personnages
 */
public final class Tri {

    /**
     * Constructeur privé : classe utilitaire, pas d'instance
     */
    private Tri() {
    }

    /**
     * Tri par insertion (en place et stable), complexité O(n²)
     * Principe : on prend les éléments un par un et on les insère à leur place
     * dans la partie déjà triée, au début de la liste
     * Méthode générique : elle trie n'importe quel type T selon le comparateur
     * Postcondition : la liste est triée par ordre croissant
     *
     * @param liste       liste à trier
     * @param comparateur ordre de tri
     * @param <T>        type des éléments
     */
    public static <T> void triParInsertion(ArrayList<T> liste, Comparator<T> comparateur) {
        for (int i = 1; i < liste.size(); i++) {
            T element = liste.get(i);
            int j = i - 1;
            while (j >= 0 && comparateur.compare(liste.get(j), element) > 0) {
                liste.set(j + 1, liste.get(j));
                j = j - 1;
            }
            liste.set(j + 1, element);
        }
    }
}
