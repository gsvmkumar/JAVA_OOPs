# Anonymous Classes

An anonymous class is a class without a name, created inline for one-time use.

## Why it exists
- Reduces boilerplate for short-lived behavior
- Useful for event handlers and custom overrides
- Often used before lambdas were available

## Real-world analogy
A one-time helper hired for a single task.

## Advantages
- Very local and concise
- Good for quick overrides

## Disadvantages
- Harder to read when logic grows
- Lambda is often cleaner for single-method interfaces

## Memory behavior
- The compiler generates a synthetic class for the anonymous implementation

## JVM behavior
- The anonymous class is loaded like a normal class at runtime

## Common mistakes
- Putting too much code inside an anonymous class
- Using it where a named class would be clearer

## Best practices
- Keep anonymous classes tiny
- Prefer lambdas for single abstract method interfaces

## Interview questions
- Why use anonymous class?
- Anonymous class vs lambda?
- Can an anonymous class have state?

## Related concepts
- Inner classes
- Lambdas
- Functional interfaces