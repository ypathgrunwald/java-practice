import java.util.ArrayList;
import java.util.Arrays;

/**
 * WArrays class contains various working with arrays problems, from simple to more complex ones
 * Array problems in this class are based on the following link
 * <a href="https://www.w3resource.com/java-exercises/array/index.php">...</a>
 * For notes on Java Arrays, ArrayLists, Generics see JavaPythonCoding/Java/Notes
 */
public class WArrays {
    private static final String NOT_IMPLEMENTED_ERROR_MESSAGE = "This method is not implemented";
    /**
     * Sum values of an array.
     */
    public int sumArrayValues(ArrayList<Integer> arr) {
        int sum = 0;
        for (Integer i: arr){
            sum += i;
        }
        return sum;
    }

    /**
     * Sort a numeric array
     */
    public void sortNumericArray(ArrayList<Integer> arInt) {
        //A Comparator can be used to compare pairs of elements.
        // The comparator can be defined by a lambda expression which is compatible with the compare() method
        // of Java's Comparator interface.
        //If null is passed into the method then items will be sorted naturally based on their data type
        // (e.g. alphabetically for strings, numerically for numbers).
        // Non-primitive types must implement Java's Comparable interface in order to be sorted
        // without a comparator.
        arInt.sort((a, b) -> -1 * a.compareTo(b));
        //TODO write test, including testing negative values or wrong values
    }

    /**
     * Sort a string array
     */
    public void sortStringArray(ArrayList<String> arStr) {
        //If null is passed into the method then items will be sorted naturally based on their data type
        arStr.sort(null);
        //TODO write test including testing wrong values
    }

    /**
     * Calculate average value of array elements
     */
    public Integer averageOfArrayElements(ArrayList<Integer> arInt){
        return sumArrayValues(arInt)/arInt.size();
    }

    //TODO's reverse int array, revers string array
    // check if array contains a specific value
    //find index of an element in  an array
    //remove specific element from an array
    //copy array using iteration
    //insert element at specific position

}
