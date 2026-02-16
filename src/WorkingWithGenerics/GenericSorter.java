package WorkingWithGenerics;

import java.util.List;

/***
 * Generic utility class that can sort a list of any type that implements Comparable</T>,
 * using an upper bounded wild card.
 * Upper bounded wild card ? extends T, means that it accepts T or any subclass (derived class) of T.
 * As information: lower bounded wild card ? super T, means it accepts T or any superclass(base-parent class) of T.
 *
 */
public class GenericSorter<T> {
    /***
     *
     * @param list List to be sorted, can be of any type that implements Comparable</T>
     * @param <T> sorted list
     */
    public static <T extends Comparable<? super T>> void sortList(List<T> list){
          list.sort(null);
    }
}
