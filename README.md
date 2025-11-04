# Animal Shelter Data Structure

An implementation of an animal shelter system that operates on a "first in, first out" (FIFO) basis, supporting both general adoptions and type-specific adoptions.

## Problem Description

The animal shelter holds only dogs and cats and operates with the following rules:
- People can adopt the "oldest" animal (based on arrival time) regardless of type
- People can specify they want a dog or cat and receive the oldest animal of that type
- People cannot select a specific individual animal
- The system must maintain strict FIFO ordering

## Implementation

### Core Classes

#### `Animal.java`
Abstract base class for all animals with:
- `name`: Animal's name
- `order`: Arrival order for FIFO implementation
- `isOlderThan()`: Method to compare arrival times

#### `Dog.java` and `Cat.java`
Simple extensions of the Animal class representing the two types of animals the shelter accepts.

#### `AnimalShelter.java`
Main data structure implementation using two separate LinkedList queues:
- One queue for dogs
- One queue for cats
- Order counter to maintain overall FIFO sequence

### Key Operations

#### `enqueue(Animal animal)`
- Adds an animal to the appropriate queue (dog or cat)
- Assigns an order number for FIFO tracking
- Time Complexity: O(1)

#### `dequeueAny()`
- Returns the oldest animal regardless of type
- Compares the front of both queues and returns whichever arrived first
- Time Complexity: O(1)

#### `dequeueDog()`
- Returns the oldest dog from the shelter
- Time Complexity: O(1)

#### `dequeueCat()`
- Returns the oldest cat from the shelter  
- Time Complexity: O(1)

#### Additional Methods
- `peek*()` methods: View oldest animals without removing them
- `get*Count()` methods: Get count of animals by type
- `isEmpty()`: Check if shelter is empty

## Data Structure Choice

**LinkedList** was chosen for the following reasons:

1. **Efficient Queue Operations**: O(1) insertion at tail and removal from head
2. **Dynamic Size**: Can grow/shrink as needed without pre-allocation
3. **Memory Efficiency**: Only allocates memory for actual animals
4. **Simple Implementation**: Built-in methods for queue operations

### Alternative Approaches Considered

1. **Single Queue with Type Checking**: Would require O(n) scanning for type-specific operations
2. **Array-based Queues**: Would require managing circular buffers and resizing
3. **Priority Queue**: Overkill since we only need FIFO ordering

## Usage Examples

```java
AnimalShelter shelter = new AnimalShelter();

// Add animals to shelter
shelter.enqueue(new Dog("Buddy"));
shelter.enqueue(new Cat("Whiskers"));
shelter.enqueue(new Dog("Max"));

// Adopt oldest animal (any type)
Animal oldest = shelter.dequeueAny(); // Returns Buddy

// Adopt oldest dog specifically
Dog oldestDog = shelter.dequeueDog(); // Returns Max

// Adopt oldest cat specifically  
Cat oldestCat = shelter.dequeueCat(); // Returns Whiskers
```

## Error Handling

The implementation includes comprehensive error handling:
- `NoSuchElementException`: When trying to adopt from empty queues
- `IllegalArgumentException`: When enqueueing null or unsupported animal types

## Testing

Two test classes are provided:

1. **`AnimalShelterDemo.java`**: Interactive demonstration of all features
2. **`AnimalShelterTest.java`**: Comprehensive unit test suite

### Running the Tests

```bash
# Compile all files
javac *.java

# Run the demo
java AnimalShelterDemo

# Run the test suite
java AnimalShelterTest
```

## Time and Space Complexity

| Operation | Time Complexity | Space Complexity |
|-----------|----------------|------------------|
| enqueue   | O(1)           | O(1)            |
| dequeueAny| O(1)           | O(1)            |
| dequeueDog| O(1)           | O(1)            |
| dequeueCat| O(1)           | O(1)            |
| peek*     | O(1)           | O(1)            |

**Overall Space Complexity**: O(n) where n is the number of animals in the shelter.

## Design Benefits

1. **Efficient Operations**: All primary operations are O(1)
2. **Type Safety**: Compile-time type checking for dog/cat operations
3. **Extensible**: Easy to add new animal types or operations
4. **Robust**: Comprehensive error handling and validation
5. **Well-Tested**: Extensive test coverage including edge cases

This implementation successfully maintains the FIFO principle while allowing both general and type-specific adoptions in constant time.