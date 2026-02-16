package WorkingWithGenerics;

public class GenericIDStudent<T> implements Entity<T>{
    private final T ID;
    private final String name;

    public GenericIDStudent(T ID, String name){
        this.ID = ID;
        this.name = name;
    }

    @Override
    public T getID() {
        return this.ID;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String toString(){
        return this.ID + " - " + this.name;
    }
}
