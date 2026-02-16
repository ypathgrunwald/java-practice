package WorkingWithGenerics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * CustomList mimics behaviours of ArrayList</E> by letting you manage elements safe with generics.
 * Internally uses List</E>
 * Operations: add(element), get(index), size(), printAll()
 * @param <E>
 */
public class CustomList <E>{
    private List<E> elements;

    public CustomList() {
        //List is an interface, to use it as List must implement all the methods.
        //Instead of initialising elements = List<E>{....} and implementing all list methods, we initialise the
        //List with an ArrayList(). ArrayList inherits from list
        elements = new ArrayList<>();
    }

    @SafeVarargs
    public CustomList(E... elements) {
        this.elements = new ArrayList<>();
        this.elements.addAll(Arrays.asList(elements));
    }


    /**
     * Adds an element to the Custom List
     * @param element to add
     */
    public void add(E element){
        elements.add(element);
    }

    /**
     * Returns element index
     * @param index to search for
     * @return element index
     */
    public E get(int index){
        if (index < 0 || index >= elements.size()) {
            throw new IndexOutOfBoundsException("Index " + index + " is out of bounds for list of size " + elements.size());
        }
        return elements.get(index);
    }

    /**
     * Returns the size of the list
     * @return list size
     */
    public int size(){
        return elements.size();
    }

    /**
     * Prints all elements
     */
    public void printAll(){
        System.out.println("List elements are: " + this); //uses the toString() method
        //Can use System.out.println(elements); ArrayList's toString() already formats the contents nicely
    }

    @Override
    public String toString() {
        return elements.toString();
    }

}
