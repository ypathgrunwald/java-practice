package WorkingWithGenerics;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/**
 *class Repository<T, E extends Entity>:
 * Holds a Map<T, E> (e.g., key = ID, value = Student)
 * Methods:
 * - void save(T id, E entity)
 * - E get(T id)
 * - List</? extends Entity> findAll() — returns all stored entities
 * - <R> List<R> map(Function</? super E,? extends R> mapper) — transforms all stored entities
 * @param <T> Key of Type T
 * @param <E> Value extends Entity
 */
public class Repository<T, E extends Entity<T>> {
    /**
     * Internal map used to store collection elements, respectively the repository
     */
    private final Map<T, E> repositoryCollection = new HashMap<>();

    /**
     * Saves an entity to the repository
     * @param id entity id
     * @param entity entity name
     */
    public void save(T id, E entity){
        repositoryCollection.put(id, entity);
    }

    /**
     * Returns the Entity associated with the ID
     * @param id of entity
     * @return entity
     */
    public E get(T id){
        return repositoryCollection.get(id);
    }

    public List<? extends Entity<T>> findAll() {
        return new ArrayList<>(repositoryCollection.values());
    }

    public <R> List<R> map(Function<? super E, ? extends R> mapper) {
        List<R> result = new ArrayList<>();
        for (E entity : repositoryCollection.values()) {
            result.add(mapper.apply(entity));
        }
        return result;
    }

    /**
     * @return repository formated as a string
     */
    @Override
    public String toString(){
        return repositoryCollection.toString();
    }
}
