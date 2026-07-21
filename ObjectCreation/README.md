# Object Creation

Object creation is the process of instantiating a class and allocating memory for it.

## Why it exists
- Produces runtime objects from class definitions
- Supports dynamic behavior
- Enables different creation patterns

## Real-world analogy
A blueprint becomes a real house after construction.

## Advantages
- Flexible runtime object creation
- Supports factories and reflection
- Enables serialization and cloning use cases

## Disadvantages
- Can be costly if overused
- Different creation paths can add complexity

## Memory behavior
- New objects are typically allocated on the heap
- References are stored in stack variables or fields

## JVM behavior
- Class loading may occur before the first object is created
- The constructor runs after memory allocation

## Common mistakes
- Forgetting constructor side effects
- Creating unnecessary temporary objects

## Best practices
- Prefer clear factory methods when creation is complex
- Keep constructors focused

## Interview questions
- Ways to create an object in Java?
- Difference between new and reflection?
- Why is cloning discouraged for many cases?

## Related concepts
- Factory pattern
- Reflection
- Serialization