package santavillage.util;

import java.util.ArrayList;
import java.util.Comparator;

/**
 * Algorithme de tri
 * Tri par insertion : simple, stable, et assez rapide pour quelques dizaines de personnages
 */
public final class Sorting {

    /**
     * Constructeur privé : classe utilitaire, pas d'instance
     */
    private Sorting() {
    }

    /**
     * Tri par insertion (en place et stable), complexité O(n²)
     * Principe : on prend les éléments un par un et on les insère à leur place
     * dans la partie déjà triée, au début de la liste
     * Méthode générique : elle trie n'importe quel type T selon le comparateur
     * Postcondition : la liste est triée par ordre croissant
     *
     * @param list       liste à trier
     * @param comparator ordre de tri
     * @param <T>        type des éléments
     */
    public static <T> void insertionSort(ArrayList<T> list, Comparator<T> comparator) {
        for (int i = 1; i < list.size(); i++) {
            T element = list.get(i);
            int j = i - 1;
            while (j >= 0 && comparator.compare(list.get(j), element) > 0) {
                list.set(j + 1, list.get(j));
                j = j - 1;
            }
            list.set(j + 1, element);
        }
    }
}
