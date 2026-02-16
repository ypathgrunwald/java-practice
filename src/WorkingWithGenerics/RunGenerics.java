package WorkingWithGenerics;

import java.util.ArrayList;
import java.util.List;

/***
 * Class is used to run various methods implemented in the generics package.
 */
public class RunGenerics {

    /**
     * Performs operations using GenericSorter
     */
    public static void workWithGenericSorter() {
        //Sort List of Integers
        ArrayList<Integer> arInt = new ArrayList<>();
        //could also be declared: List<Integer> intList = new ArrayList<>(Arrays.asList(5, 2, 9, 1, 3));
        arInt.add(5);
        arInt.add(3);
        arInt.add(-3);
        arInt.add(8);
        arInt.add(0);

        System.out.println("Original Integer Array is: ");
        System.out.println(arInt);
        System.out.println("Sorted Integer Array is: ");
        GenericSorter.sortList(arInt);
        System.out.println(arInt);


        //Sort List of Students
        ArrayList<Student> stdList = new ArrayList<>();
        stdList.add(new Student(1, "x"));
        stdList.add(new Student(2, "f"));
        GenericSorter.sortList(stdList);
        System.out.println(stdList);

    }

    /**
     * Performs operations using CustomList
     */
    public static void workWithCustomList(){
        CustomList<String> stringCustomList = new CustomList<>();
        stringCustomList.add("FirstString");
        stringCustomList.add("SecondString");
        stringCustomList.printAll();
        System.out.println("Size of list is: " + stringCustomList.size());
        String firstStringElement = stringCustomList.get(0);
        System.out.println("First element is : " + firstStringElement);

        CustomList<Student> studentCustomList = new CustomList<>();
        studentCustomList.add(new Student(1, "S1"));
        studentCustomList.add(new Student(2, "S2"));
        studentCustomList.add(new Student(3, "S3"));
        studentCustomList.printAll();
        System.out.println("Size of list is: " + studentCustomList.size());
        Student studentAtIdxTwo = studentCustomList.get(2);
        System.out.println("3rd Student is : " + studentAtIdxTwo);

    }

    public static void workWithGenericRepository(){

        Repository<String, GenericIDStudent<String>> studentsRepository = new Repository<>();
        //For a GenericIDStudent the repository key is of type String and the ID is of type String
        studentsRepository.save("student1RepositoryID", new GenericIDStudent<>("StudentID1", "FirstStudent"));
        studentsRepository.save("student2RepositoryID", new GenericIDStudent<>("StudentID2", "SecondStudent"));
        GenericIDStudent<String> st1 = studentsRepository.get("student1RepositoryID");
        System.out.println(st1.toString());
        List<? extends Entity<String>> allStudents = studentsRepository.findAll();
        System.out.println(allStudents);
        List<String> ids = studentsRepository.map(Entity::getID);
        System.out.println(ids);


        //For a GenericIDTeacher the repository key is Integer and the ID is Integer
        Repository<Integer, GenericIDTeacher<Integer>> teacherRepository = new Repository<>();
        teacherRepository.save(1, new GenericIDTeacher<>(10, "FirstStudent"));
        teacherRepository.save(2, new GenericIDTeacher<>(11, "SecondStudent"));
        GenericIDTeacher<Integer> teacher1 = teacherRepository.get(1);
        System.out.println(teacher1.toString());
        List<? extends Entity<Integer>> allTeachers = teacherRepository.findAll();
        System.out.println(allTeachers);

    }
}
