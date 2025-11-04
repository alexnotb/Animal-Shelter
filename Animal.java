/**
 * Base Animal class representing animals in the shelter
 */
public abstract class Animal {
    private String name;
    private int order; // Tracks arrival order for FIFO implementation
    
    public Animal(String name) {
        this.name = name;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public int getOrder() {
        return order;
    }
    
    public void setOrder(int order) {
        this.order = order;
    }
    
    /**
     * Determines if this animal is older than another animal
     * (arrived earlier = lower order number)
     */
    public boolean isOlderThan(Animal other) {
        return this.order < other.order;
    }
    
    @Override
    public String toString() {
        return getClass().getSimpleName() + ": " + name + " (Order: " + order + ")";
    }
}