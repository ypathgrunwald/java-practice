/**
 * Tests working with arrays class
 */
import org.junit.Assert;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.sql.Array;
import java.util.ArrayList;
import java.util.Arrays;

class WArraysTests {
    WArrays workingWithArrays;
    @BeforeEach
    public void setup(){
        workingWithArrays = new WArrays();
    }


    /**
     * Test sum array
     */
    @Test
    void testSumArray(){
        ArrayList<Integer> arrToTest = new ArrayList<>(Arrays.asList(4, -1, 0, 7));
      //  try {
            int sum = workingWithArrays.sumArrayValues(arrToTest);
            Assertions.assertEquals(10, sum);
      //  }
      //  catch (Exception ex){
      //      System.out.println(ex.getMessage());
      //  }

    }

    /**
     * Test sort numeric array
     */
    @Test
    void testSortNumericArray(){
        ArrayList<Integer> arrToTest = new ArrayList<>(Arrays.asList(4, -1, 0, 7));
       // Assert.assertArrayEquals(new Array);
    }

    /**
     * Test sort string array
     */
    @Test
    void testSortStringArray(){

    }

    @Test
    void testAverageOfArrayElements(){

    }

    @Test
    void testFindIndexOfElement(){

    }

    @Test
    void testRemoveElement(){

    }
}
