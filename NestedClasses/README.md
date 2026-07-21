# Nested Classes

Nested classes are classes declared inside another class, including static nested classes.

## Why it exists
- Improves grouping of related types
- Helps with helper classes that belong with the outer class
- Reduces namespace clutter

## Real-world analogy
A hospital may have an internal billing desk that belongs to the hospital structure.

## Advantages
- Better organization
- Can improve encapsulation
- Useful for builders and helpers

## Disadvantages
- Can be overused
- May hide important design boundaries

## Memory behavior
- Static nested classes do not hold an outer instance reference
- Non-static inner classes do

## JVM behavior
- Compiled into separate class files with synthetic naming

## Common mistakes
- Using nested classes when top-level classes are clearer
- Confusing static nested classes with inner classes

## Best practices
- Use static nested classes for helpers
- Use inner classes only when outer state is needed

## Interview questions
- Static nested class vs inner class?
- When should nested classes be used?

## Related concepts
- Inner classes
- Anonymous classes