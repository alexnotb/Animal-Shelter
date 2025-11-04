import java.util.NoSuchElementException;

/**
 * Comprehensive test suite for AnimalShelter
 * Tests all functionality including edge cases and error conditions
 */
public class AnimalShelterTest {
    
    private static int testCount = 0;
    private static int passCount = 0;
    
    public static void main(String[] args) {
        System.out.println("=== AnimalShelter Test Suite ===\n");
        
        testBasicEnqueue();
        testDequeueAny();
        testDequeueDog();
        testDequeueCat();
        testFIFOOrder();
        testEmptyShelter();
        testPeekOperations();
        testErrorHandling();
        testMixedOperations();
        
        System.out.println("\n=== Test Results ===");
        System.out.println("Tests passed: " + passCount + "/" + testCount);
        
        if (passCount == testCount) {
            System.out.println("All tests PASSED! ✓");
        } else {
            System.out.println("Some tests FAILED! ✗");
        }
    }
    
    private static void testBasicEnqueue() {
        System.out.println("Testing basic enqueue operations:");
        AnimalShelter shelter = new AnimalShelter();
        
        assertTrue(shelter.isEmpty(), "New shelter should be empty");
        assertEquals(0, shelter.getTotalCount(), "New shelter should have 0 animals");
        
        shelter.enqueue(new Dog("Buddy"));
        assertFalse(shelter.isEmpty(), "Shelter should not be empty after adding animal");
        assertEquals(1, shelter.getTotalCount(), "Should have 1 animal after adding 1");
        assertEquals(1, shelter.getDogCount(), "Should have 1 dog");
        assertEquals(0, shelter.getCatCount(), "Should have 0 cats");
        
        shelter.enqueue(new Cat("Whiskers"));
        assertEquals(2, shelter.getTotalCount(), "Should have 2 animals");
        assertEquals(1, shelter.getDogCount(), "Should still have 1 dog");
        assertEquals(1, shelter.getCatCount(), "Should have 1 cat");
        
        System.out.println();
    }
    
    private static void testDequeueAny() {
        System.out.println("Testing dequeueAny operation:");
        AnimalShelter shelter = new AnimalShelter();
        
        Dog dog1 = new Dog("First");
        Cat cat1 = new Cat("Second");
        
        shelter.enqueue(dog1);
        shelter.enqueue(cat1);
        
        Animal adopted = shelter.dequeueAny();
        assertEquals("First", adopted.getName(), "Should adopt first animal (FIFO)");
        assertTrue(adopted instanceof Dog, "First animal should be a dog");
        assertEquals(1, shelter.getTotalCount(), "Should have 1 animal left");
        
        Animal adopted2 = shelter.dequeueAny();
        assertEquals("Second", adopted2.getName(), "Should adopt second animal");
        assertTrue(adopted2 instanceof Cat, "Second animal should be a cat");
        assertTrue(shelter.isEmpty(), "Shelter should be empty");
        
        System.out.println();
    }
    
    private static void testDequeueDog() {
        System.out.println("Testing dequeueDog operation:");
        AnimalShelter shelter = new AnimalShelter();
        
        shelter.enqueue(new Cat("Cat1"));
        shelter.enqueue(new Dog("Dog1"));
        shelter.enqueue(new Dog("Dog2"));
        shelter.enqueue(new Cat("Cat2"));
        
        Dog adopted = shelter.dequeueDog();
        assertEquals("Dog1", adopted.getName(), "Should adopt first dog");
        assertEquals(3, shelter.getDogCount() + shelter.getCatCount(), "Should have 3 animals left");
        
        Dog adopted2 = shelter.dequeueDog();
        assertEquals("Dog2", adopted2.getName(), "Should adopt second dog");
        assertEquals(0, shelter.getDogCount(), "Should have no dogs left");
        assertEquals(2, shelter.getCatCount(), "Should still have 2 cats");
        
        System.out.println();
    }
    
    private static void testDequeueCat() {
        System.out.println("Testing dequeueCat operation:");
        AnimalShelter shelter = new AnimalShelter();
        
        shelter.enqueue(new Dog("Dog1"));
        shelter.enqueue(new Cat("Cat1"));
        shelter.enqueue(new Cat("Cat2"));
        shelter.enqueue(new Dog("Dog2"));
        
        Cat adopted = shelter.dequeueCat();
        assertEquals("Cat1", adopted.getName(), "Should adopt first cat");
        
        Cat adopted2 = shelter.dequeueCat();
        assertEquals("Cat2", adopted2.getName(), "Should adopt second cat");
        assertEquals(0, shelter.getCatCount(), "Should have no cats left");
        assertEquals(2, shelter.getDogCount(), "Should still have 2 dogs");
        
        System.out.println();
    }
    
    private static void testFIFOOrder() {
        System.out.println("Testing FIFO order preservation:");
        AnimalShelter shelter = new AnimalShelter();
        
        // Add animals in specific order
        String[] expectedOrder = {"Animal1", "Animal2", "Animal3", "Animal4"};
        shelter.enqueue(new Dog("Animal1"));
        shelter.enqueue(new Cat("Animal2"));
        shelter.enqueue(new Dog("Animal3"));
        shelter.enqueue(new Cat("Animal4"));
        
        // Adopt all using dequeueAny and verify order
        for (int i = 0; i < expectedOrder.length; i++) {
            Animal adopted = shelter.dequeueAny();
            assertEquals(expectedOrder[i], adopted.getName(), 
                "Animal " + (i+1) + " should be " + expectedOrder[i]);
        }
        
        System.out.println();
    }
    
    private static void testEmptyShelter() {
        System.out.println("Testing empty shelter operations:");
        AnimalShelter shelter = new AnimalShelter();
        
        assertTrue(shelter.isEmpty(), "New shelter should be empty");
        assertEquals(0, shelter.getTotalCount(), "Empty shelter should have 0 count");
        assertNull(shelter.peekAny(), "Peek on empty shelter should return null");
        assertNull(shelter.peekDog(), "Peek dog on empty shelter should return null");
        assertNull(shelter.peekCat(), "Peek cat on empty shelter should return null");
        
        System.out.println();
    }
    
    private static void testPeekOperations() {
        System.out.println("Testing peek operations:");
        AnimalShelter shelter = new AnimalShelter();
        
        shelter.enqueue(new Dog("FirstDog"));
        shelter.enqueue(new Cat("FirstCat"));
        
        Animal peekedAny = shelter.peekAny();
        Dog peekedDog = shelter.peekDog();
        Cat peekedCat = shelter.peekCat();
        
        assertEquals("FirstDog", peekedAny.getName(), "Peek any should return oldest");
        assertEquals("FirstDog", peekedDog.getName(), "Peek dog should return oldest dog");
        assertEquals("FirstCat", peekedCat.getName(), "Peek cat should return oldest cat");
        
        // Verify peek doesn't remove animals
        assertEquals(2, shelter.getTotalCount(), "Peek should not remove animals");
        
        System.out.println();
    }
    
    private static void testErrorHandling() {
        System.out.println("Testing error handling:");
        AnimalShelter shelter = new AnimalShelter();
        
        // Test dequeue from empty shelter
        assertThrows(NoSuchElementException.class, () -> shelter.dequeueAny(), 
            "Should throw exception when dequeuing from empty shelter");
        assertThrows(NoSuchElementException.class, () -> shelter.dequeueDog(), 
            "Should throw exception when dequeuing dog from empty shelter");
        assertThrows(NoSuchElementException.class, () -> shelter.dequeueCat(), 
            "Should throw exception when dequeuing cat from empty shelter");
        
        // Test dequeue specific type when none available
        shelter.enqueue(new Dog("OnlyDog"));
        assertThrows(NoSuchElementException.class, () -> shelter.dequeueCat(), 
            "Should throw exception when no cats available");
        
        shelter.dequeueDog(); // Remove the dog
        shelter.enqueue(new Cat("OnlyCat"));
        assertThrows(NoSuchElementException.class, () -> shelter.dequeueDog(), 
            "Should throw exception when no dogs available");
        
        // Test null animal
        assertThrows(IllegalArgumentException.class, () -> shelter.enqueue(null), 
            "Should throw exception when enqueuing null");
        
        System.out.println();
    }
    
    private static void testMixedOperations() {
        System.out.println("Testing mixed operations scenario:");
        AnimalShelter shelter = new AnimalShelter();
        
        // Complex scenario simulating real shelter operations
        shelter.enqueue(new Dog("Buddy"));
        shelter.enqueue(new Cat("Whiskers"));
        assertEquals("Buddy", shelter.peekAny().getName(), "Oldest should be Buddy");
        
        shelter.enqueue(new Dog("Max"));
        Dog adoptedDog = shelter.dequeueDog();
        assertEquals("Buddy", adoptedDog.getName(), "Should adopt oldest dog (Buddy)");
        
        shelter.enqueue(new Cat("Fluffy"));
        assertEquals("Whiskers", shelter.peekAny().getName(), "Oldest should now be Whiskers");
        
        Cat adoptedCat = shelter.dequeueCat();
        assertEquals("Whiskers", adoptedCat.getName(), "Should adopt oldest cat (Whiskers)");
        
        Animal adoptedAny = shelter.dequeueAny();
        assertEquals("Max", adoptedAny.getName(), "Next oldest should be Max");
        
        assertEquals(1, shelter.getTotalCount(), "Should have 1 animal left");
        
        System.out.println();
    }
    
    // Test utility methods
    private static void assertTrue(boolean condition, String message) {
        testCount++;
        if (condition) {
            passCount++;
            System.out.println("  ✓ " + message);
        } else {
            System.out.println("  ✗ " + message);
        }
    }
    
    private static void assertFalse(boolean condition, String message) {
        assertTrue(!condition, message);
    }
    
    private static void assertEquals(Object expected, Object actual, String message) {
        testCount++;
        if ((expected == null && actual == null) || 
            (expected != null && expected.equals(actual))) {
            passCount++;
            System.out.println("  ✓ " + message);
        } else {
            System.out.println("  ✗ " + message + " (Expected: " + expected + ", Actual: " + actual + ")");
        }
    }
    
    private static void assertNull(Object object, String message) {
        assertEquals(null, object, message);
    }
    
    private static void assertThrows(Class<? extends Exception> expectedException, 
                                   Runnable action, String message) {
        testCount++;
        try {
            action.run();
            System.out.println("  ✗ " + message + " (No exception thrown)");
        } catch (Exception e) {
            if (expectedException.isInstance(e)) {
                passCount++;
                System.out.println("  ✓ " + message);
            } else {
                System.out.println("  ✗ " + message + " (Wrong exception type: " + e.getClass().getSimpleName() + ")");
            }
        }
    }
    
    @FunctionalInterface
    interface Runnable {
        void run() throws Exception;
    }
}