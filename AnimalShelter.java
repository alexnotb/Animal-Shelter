import java.util.LinkedList;
import java.util.NoSuchElementException;

/**
 * Animal Shelter implementation using FIFO (First In, First Out) principle
 * 
 * This shelter maintains separate queues for dogs and cats, but also tracks
 * the overall arrival order to support dequeueAny() operation which returns
 * the oldest animal regardless of type.
 */
public class AnimalShelter {
    private LinkedList<Dog> dogs;
    private LinkedList<Cat> cats;
    private int order; // Counter to track arrival order
    
    public AnimalShelter() {
        dogs = new LinkedList<>();
        cats = new LinkedList<>();
        order = 0;
    }
    
    /**
     * Adds an animal to the shelter
     * Dogs go to the dog queue, cats go to the cat queue
     * Each animal gets assigned an order number for FIFO tracking
     */
    public void enqueue(Animal animal) {
        if (animal == null) {
            throw new IllegalArgumentException("Animal cannot be null");
        }
        
        animal.setOrder(order++);
        
        if (animal instanceof Dog) {
            dogs.addLast((Dog) animal);
        } else if (animal instanceof Cat) {
            cats.addLast((Cat) animal);
        } else {
            throw new IllegalArgumentException("Only dogs and cats are accepted");
        }
    }
    
    /**
     * Adopts the oldest animal (regardless of type) from the shelter
     * Compares the front of both queues and returns whichever arrived first
     */
    public Animal dequeueAny() {
        if (dogs.isEmpty() && cats.isEmpty()) {
            throw new NoSuchElementException("No animals available for adoption");
        }
        
        if (dogs.isEmpty()) {
            return dequeueCat();
        }
        
        if (cats.isEmpty()) {
            return dequeueDog();
        }
        
        // Both queues have animals, return the older one
        Dog oldestDog = dogs.peekFirst();
        Cat oldestCat = cats.peekFirst();
        
        if (oldestDog.isOlderThan(oldestCat)) {
            return dequeueDog();
        } else {
            return dequeueCat();
        }
    }
    
    /**
     * Adopts the oldest dog from the shelter
     */
    public Dog dequeueDog() {
        if (dogs.isEmpty()) {
            throw new NoSuchElementException("No dogs available for adoption");
        }
        return dogs.removeFirst();
    }
    
    /**
     * Adopts the oldest cat from the shelter
     */
    public Cat dequeueCat() {
        if (cats.isEmpty()) {
            throw new NoSuchElementException("No cats available for adoption");
        }
        return cats.removeFirst();
    }
    
    /**
     * Returns the number of dogs in the shelter
     */
    public int getDogCount() {
        return dogs.size();
    }
    
    /**
     * Returns the number of cats in the shelter
     */
    public int getCatCount() {
        return cats.size();
    }
    
    /**
     * Returns the total number of animals in the shelter
     */
    public int getTotalCount() {
        return dogs.size() + cats.size();
    }
    
    /**
     * Checks if the shelter is empty
     */
    public boolean isEmpty() {
        return dogs.isEmpty() && cats.isEmpty();
    }
    
    /**
     * Peeks at the oldest animal without removing it
     */
    public Animal peekAny() {
        if (dogs.isEmpty() && cats.isEmpty()) {
            return null;
        }
        
        if (dogs.isEmpty()) {
            return cats.peekFirst();
        }
        
        if (cats.isEmpty()) {
            return dogs.peekFirst();
        }
        
        Dog oldestDog = dogs.peekFirst();
        Cat oldestCat = cats.peekFirst();
        
        return oldestDog.isOlderThan(oldestCat) ? oldestDog : oldestCat;
    }
    
    /**
     * Peeks at the oldest dog without removing it
     */
    public Dog peekDog() {
        return dogs.isEmpty() ? null : dogs.peekFirst();
    }
    
    /**
     * Peeks at the oldest cat without removing it
     */
    public Cat peekCat() {
        return cats.isEmpty() ? null : cats.peekFirst();
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Animal Shelter Status:\n");
        sb.append("Dogs (").append(dogs.size()).append("): ").append(dogs).append("\n");
        sb.append("Cats (").append(cats.size()).append("): ").append(cats).append("\n");
        sb.append("Total animals: ").append(getTotalCount());
        return sb.toString();
    }
}