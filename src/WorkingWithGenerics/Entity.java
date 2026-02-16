package WorkingWithGenerics;

/**
 * An Entity is used in a collection of elements
 * An element consists of Key of generic Type T and a value of type E extends Entity
 * An Entity must have an ID and a Name
 */
public interface Entity<T> {
    /**
     * Entity ID
     * @return entity ID
     */
    T getID();

    /**
     * Entity Name
     * @return entity name
     */
    String getName();
}
