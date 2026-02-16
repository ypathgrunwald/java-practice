/**
 * Tests working with Generics by testing following classes:
 * Custom List
 * Student
 * GenericSorter
 */
import WorkingWithGenerics.CustomList;
import WorkingWithGenerics.Student;
import org.junit.Assert;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.sql.Array;
import java.util.ArrayList;
import java.util.Arrays;

public class GenericsTests {
    //TODO Discuss with AI how to write tests for generic, since CustomList can be tested with many types, when to stop
    //TODO are the tests I have written ok? ask AI
  @Test
  void testCustomListAddStringElementAndGetIndex(){
      CustomList<String> strList = new CustomList<>();
      strList.add("Str1");
      Assertions.assertEquals("Str1", strList.get(0));
  }
  @Test
  void testCustomListAddStudentElementAndGetIndex() {
      CustomList<Student> stdList = new CustomList<>();
      Student std1 = new Student(1, "S1");
      stdList.add(std1);
      Assertions.assertEquals(std1, stdList.get(0));
  }
}
