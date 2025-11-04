/**
 * Demo class to test the AnimalShelter functionality
 * Demonstrates all operations: enqueue, dequeueAny, dequeueDog, dequeueCat
 */
public class AnimalShelterDemo {
    
    public static void main(String[] args) {
        System.out.println("=== Animal Shelter Demo ===\n");
        
        AnimalShelter shelter = new AnimalShelter();
        
        // Test 1: Basic enqueue operations
        System.out.println("1. Adding animals to the shelter:");
        shelter.enqueue(new Dog("Buddy"));
        System.out.println("   Added: Buddy (Dog)");
        
        shelter.enqueue(new Cat("Whiskers"));
        System.out.println("   Added: Whiskers (Cat)");
        
        shelter.enqueue(new Dog("Max"));
        System.out.println("   Added: Max (Dog)");
        
        shelter.enqueue(new Cat("Fluffy"));
        System.out.println("   Added: Fluffy (Cat)");
        
        shelter.enqueue(new Dog("Rex"));
        System.out.println("   Added: Rex (Dog)");
        
        System.out.println("\n" + shelter + "\n");
        
        // Test 2: Dequeue any (oldest animal)
        System.out.println("2. Adopting oldest animal (any type):");
        Animal adopted1 = shelter.dequeueAny();
        System.out.println("   Adopted: " + adopted1);
        System.out.println("   Remaining: " + shelter.getTotalCount() + " animals\n");
        
        // Test 3: Dequeue specific dog
        System.out.println("3. Adopting oldest dog:");
        Dog adoptedDog = shelter.dequeueDog();
        System.out.println("   Adopted: " + adoptedDog);
        System.out.println("   Dogs remaining: " + shelter.getDogCount() + "\n");
        
        // Test 4: Dequeue specific cat
        System.out.println("4. Adopting oldest cat:");
        Cat adoptedCat = shelter.dequeueCat();
        System.out.println("   Adopted: " + adoptedCat);
        System.out.println("   Cats remaining: " + shelter.getCatCount() + "\n");
        
        System.out.println(shelter + "\n");
        
        // Test 5: Peek operations (look without removing)
        System.out.println("5. Peeking at animals (without adopting):");
        Animal nextAny = shelter.peekAny();
        Dog nextDog = shelter.peekDog();
        Cat nextCat = shelter.peekCat();
        
        System.out.println("   Next any animal: " + nextAny);
        System.out.println("   Next dog: " + nextDog);
        System.out.println("   Next cat: " + nextCat + "\n");
        
        // Test 6: Continue adoptions until empty
        System.out.println("6. Adopting remaining animals:");
        while (!shelter.isEmpty()) {
            Animal adopted = shelter.dequeueAny();
            System.out.println("   Adopted: " + adopted);
        }
        
        System.out.println("\n" + shelter + "\n");
        
        // Test 7: Error handling - try to adopt from empty shelter
        System.out.println("7. Testing empty shelter behavior:");
        try {
            shelter.dequeueAny();
        } catch (Exception e) {
            System.out.println("   Expected error: " + e.getMessage());
        }
        
        try {
            shelter.dequeueDog();
        } catch (Exception e) {
            System.out.println("   Expected error: " + e.getMessage());
        }
        
        try {
            shelter.dequeueCat();
        } catch (Exception e) {
            System.out.println("   Expected error: " + e.getMessage());
        }
        
        // Test 8: FIFO verification with mixed types
        System.out.println("\n8. FIFO Order Verification Test:");
        AnimalShelter testShelter = new AnimalShelter();
        
        testShelter.enqueue(new Cat("First Cat"));
        testShelter.enqueue(new Dog("First Dog"));
        testShelter.enqueue(new Cat("Second Cat"));
        testShelter.enqueue(new Dog("Second Dog"));
        
        System.out.println("   Added in order: First Cat, First Dog, Second Cat, Second Dog");
        System.out.println("   Adopting with dequeueAny() should maintain FIFO order:");
        
        for (int i = 0; i < 4; i++) {
            Animal adopted = testShelter.dequeueAny();
            System.out.println("   Adoption " + (i+1) + ": " + adopted);
        }
        
        System.out.println("\n=== Demo Complete ===");
    }
}