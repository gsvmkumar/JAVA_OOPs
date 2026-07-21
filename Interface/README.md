# Interface

An interface defines a pure contract for behavior that multiple classes can implement.

## Why it exists
- Supports multiple inheritance of type
- Promotes loose coupling
- Helps design flexible systems

## Real-world analogy
A payment gateway can support card, UPI, and wallet providers as long as each follows the same payment contract.

## Advantages
- Multiple implementation choice
- Strong abstraction boundary
- Easier testing with mock implementations

## Disadvantages
- Can fragment behavior if overused
- Evolving interfaces can affect many classes

## Memory behavior
- Interfaces are class metadata, not objects
- Implementing objects still live on the heap

## JVM behavior
- The JVM resolves the actual implementation at runtime
- Default and private interface methods are stored as part of the interface contract

## Common mistakes
- Putting business state into interfaces
- Creating interfaces with one implementation only and no future need
- Ignoring conflict resolution with multiple interfaces

## Best practices
- Use interfaces for role-based design
- Keep contracts small and focused
- Prefer composition with interfaces for extension points

## Interview questions
- Difference between interface and abstract class?
- What is the diamond problem?
- Why were default methods introduced?
- Can interfaces have private methods?

## Related concepts
- Abstraction
- Polymorphism
- Dependency injection