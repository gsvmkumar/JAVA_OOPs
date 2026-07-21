# Cloneable

Cloneable marks that an object may be copied using clone() when the class explicitly supports it.

## Why it exists
- Supports object copying
- Useful for shallow or deep copy patterns
- Helpful in legacy APIs

## Real-world analogy
Photocopying a form can produce a similar copy, but attached documents may still need manual duplication.

## Advantages
- Simple copy mechanism
- Can be customized for deep copy

## Disadvantages
- Clone behavior is subtle
- Easy to misuse or forget deep copy handling

## Memory behavior
- Clone typically creates a new heap object
- Nested references may still point to the same objects in a shallow copy

## JVM behavior
- clone() is a native-style object copy mechanism inherited from Object

## Common mistakes
- Assuming clone() performs deep copy automatically
- Not implementing Cloneable and still calling clone()

## Best practices
- Prefer copy constructors or factory methods when possible
- Implement deep copy deliberately

## Interview questions
- Why is clone considered tricky?
- Difference between shallow and deep copy?
- Why does clone throw CloneNotSupportedException?

## Related concepts
- Object class
- Copying
- Immutability