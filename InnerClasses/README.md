# Inner Classes

An inner class is a class defined inside another class, usually to support tightly coupled behavior.

## Why it exists
- Groups related behavior together
- Improves encapsulation
- Helps model helper objects closely tied to an outer object

## Real-world analogy
A car dashboard has internal components that are only meaningful within the car.

## Advantages
- Better encapsulation
- Access to outer class members
- Useful for event handling and helper logic

## Disadvantages
- Can make code harder to read if overused
- Outer and inner class lifecycle can be confusing

## Memory behavior
- Non-static inner class holds a reference to the outer class instance
- Local and anonymous inner classes are scoped to the enclosing method

## JVM behavior
- The compiler generates synthetic references and class files for inner classes

## Common mistakes
- Using inner classes when separate top-level classes are cleaner
- Forgetting outer instance reference cost

## Best practices
- Use inner classes for tight coupling only
- Prefer static nested classes when outer instance is not required

## Interview questions
- Difference between inner class and static nested class?
- Why does a non-static inner class need an outer instance?
- What is an anonymous inner class?

## Related concepts
- Nested classes
- Anonymous classes
- Encapsulation