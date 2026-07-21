# Abstraction

Abstraction means showing only the essential behavior and hiding implementation details.

## Why it exists
- Helps focus on what an object does instead of how it does it
- Supports clean architecture
- Makes code easier to swap and extend

## Real-world analogy
You drive a car using steering, brake, and accelerator pedals without knowing the exact engine internals.

## Advantages
- Reduces complexity
- Improves flexibility
- Encourages loose coupling

## Disadvantages
- Can introduce extra layers
- May be overused in small programs

## Memory behavior
- Abstract types live as class metadata in the method area/metaspace
- Concrete objects created from abstract references still live on the heap

## JVM behavior
- The JVM resolves the actual overridden method at runtime for abstract references

## Common mistakes
- Confusing abstraction with encapsulation
- Creating abstract classes with no useful contract
- Overengineering tiny programs

## Best practices
- Use abstraction to define stable contracts
- Keep abstract APIs focused
- Prefer interface when only behavior is needed

## Interview questions
- Why can an abstract class not be instantiated?
- Why do abstract classes have constructors?
- Difference between abstract class and interface?
- What is runtime polymorphism?

## Related concepts
- Interface
- Polymorphism
- Encapsulation