package WorkingWithGenerics;

/***
 * Student class with ID and student name implementing comparable
 * Compares students by ID
 */
public class Student implements Comparable<Student>{

    private final int ID;
    private final String name;

    public int getID() {
        return ID;
    }

    public String getName() {
        return name;
    }

    public Student(int studentID, String studentName){
        ID = studentID;
        name = studentName;
    }

    @Override
    public int compareTo(Student o) {
        return Integer.compare(o.ID, this.ID);
    }

    @Override
    public String toString(){
        return this.ID + " - " + this.name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Student other)) return false;
        return this.ID == other.ID;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(ID);
    }
}
