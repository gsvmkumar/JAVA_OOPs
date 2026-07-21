# Builder

Builder separates object construction from object representation.

## Why it exists
- Handles objects with many optional fields
- Improves readability over telescoping constructors
- Supports immutable object creation

## Real-world analogy
Ordering a custom pizza: you choose crust, topping, and size step by step.

## Advantages
- Clear construction flow
- Good for immutable objects
- Avoids constructor overload complexity

## Disadvantages
- More code than a simple constructor
- Can be unnecessary for simple objects

## Memory behavior
- The builder is temporary; the built object is the final heap object

## JVM behavior
- The object is only created when build() is called

## Common mistakes
- Using builder for trivial classes
- Forgetting validation before build

## Best practices
- Use builder for optional fields and readability
- Validate in build()

## Interview questions
- Why is builder useful?
- Builder vs constructor?
- How does builder support immutability?

## Related concepts
- Immutability
- Factory
- Encapsulation