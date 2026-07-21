# Object Class

Every Java class implicitly extends Object, which provides the root-level common behavior of all classes.

## Why it exists
- Gives every class a shared base type
- Provides universal methods like toString, equals, and hashCode
- Supports collections and polymorphism at the root level

## Real-world analogy
Every company employee may have a common identity card format even if job roles differ.

## Advantages
- Shared API for all objects
- Consistent behavior across the language
- Useful for debugging and collections

## Disadvantages
- Some methods like finalize are historical and discouraged
- Default implementations are often not enough for domain models

## Memory behavior
- Object identity is tied to heap address or object identity hash behavior
- equals compares logical equality, not raw memory location

## JVM behavior
- Object methods are resolved dynamically
- monitor methods like wait and notify interact with synchronization

## Common mistakes
- Confusing equals with ==
- Forgetting to override hashCode with equals
- Using finalize in modern code

## Best practices
- Override toString, equals, and hashCode together
- Prefer composition and explicit cleanup over finalize

## Interview questions
- Difference between equals and ==?
- Why must hashCode be consistent with equals?
- What is shallow copy vs deep copy?
- Why is finalize deprecated?

## Related concepts
- Collections
- Cloning
- Identity vs equality