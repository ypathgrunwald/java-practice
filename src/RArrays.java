import java.util.ArrayList;
import java.util.Arrays;

/**
 * Runs operations on the Work Arrays Class WArrays
 */
public class RArrays {
    /**
     * WorkArrays class, that holds methods for working with Arrays
     */
    private final WArrays workingWithArrays;

    public RArrays(){
        workingWithArrays = new WArrays();
    }

    /**
     * Runs methods of WArrays class, exercises for working with Arrays
     */
    public void runArrayExercises(){
        ArrayList<Integer> intArray = new ArrayList<Integer>(Arrays.asList(1, 30, 89, 23, 8, 0, 1, 8, 10));
        ArrayList<String>  strArray = new ArrayList<String>(Arrays.asList("ana", "xena", "vlad", "bianca"));
        try {
            int sumArr = workingWithArrays.sumArrayValues(intArray);
            System.out.println("****SUM ARRAY ELEMENTS FOR ARRAY: ");
            System.out.println(intArray);
            System.out.println("sum = " + sumArr); //String.valueOf(sumArr)

            System.out.println("****SORT INT ARRAY: ");
            System.out.println(intArray);
            workingWithArrays.sortNumericArray(intArray);
            System.out.println("Sorted array is:");
            System.out.println(intArray);

            System.out.println("****SORT STRING ARRAY: ");
            System.out.println(strArray);
            workingWithArrays.sortStringArray(strArray);
            System.out.println("Sorted array is:");
            System.out.println(strArray);

            System.out.println("****CALCULATE ARRAY AVERAGE: ");
            System.out.println(intArray);
            Integer avr = workingWithArrays.averageOfArrayElements(intArray);
            System.out.println("Array average is:");
            System.out.println(avr);
        }
        catch (Exception ex){
            System.out.println(ex.getMessage());
        }
    }
}
