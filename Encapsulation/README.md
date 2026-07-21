# Encapsulation

Encapsulation means wrapping data and behavior into a single unit and restricting direct access to internal state.

## Why it exists
- Protects data from invalid updates
- Keeps code easier to maintain
- Reduces coupling between classes

## Real-world analogy
A bank account gives you controlled access through deposit and withdraw methods instead of letting anyone change the balance directly.

## Advantages
- Data hiding
- Validation at the boundary
- Better maintainability
- Easier refactoring

## Disadvantages
- More boilerplate
- Can feel restrictive for very small models

## Memory behavior
- Object state lives on the heap
- Private fields are still stored in the object, but only class methods can mutate them safely

## JVM behavior
- JVM enforces access control at compile time and runtime
- Getter/setter calls add a small method-call overhead, which is normally negligible

## Common mistakes
- Making fields public
- Skipping validation in setters
- Returning mutable internal references directly

## Best practices
- Keep fields private
- Validate in setters or constructors
- Prefer immutability where possible
- Expose behavior, not raw data

## Interview questions
- What is data hiding?
- Why are getters and setters used?
- Can encapsulation exist without abstraction?
- How does encapsulation support loose coupling?

## Related concepts
- Abstraction
- Immutable objects
- Validation
- Loose coupling