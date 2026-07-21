# Dependency Injection

Dependency Injection supplies required dependencies from the outside instead of creating them internally.

## Why it exists
- Reduces coupling
- Improves testability
- Makes dependencies explicit

## Real-world analogy
A chef receives ingredients from the kitchen instead of growing them in the restaurant.

## Advantages
- Better modularity
- Easier mocking in tests
- Cleaner architecture

## Disadvantages
- More setup code
- Can feel abstract for beginners

## Memory behavior
- The injected dependency is still a heap object; ownership is just externalized

## JVM behavior
- Injection is a design practice, not a JVM feature

## Common mistakes
- Creating dependencies deep inside classes
- Injecting too many unrelated collaborators

## Best practices
- Inject interfaces, not concrete classes
- Keep constructor injection simple and explicit

## Interview questions
- Why is dependency injection useful?
- Constructor injection vs setter injection?
- How is DI related to loose coupling?

## Related concepts
- Interface
- Factory
- Testing