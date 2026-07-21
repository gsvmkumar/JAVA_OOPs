# Lambda Expressions

Lambda expressions provide a concise way to implement functional interfaces.

## Why it exists
- Reduces boilerplate
- Improves readability for small behavior blocks
- Works naturally with collections and streams

## Real-world analogy
A quick instruction like "sort by salary" can be expressed inline instead of building a full class.

## Advantages
- Less code
- Easy to pass behavior
- Great with streams and comparators

## Disadvantages
- Can become unreadable if too large
- Harder to debug when overused

## Memory behavior
- Lambdas are runtime-generated implementations of functional interfaces

## JVM behavior
- The JVM uses invokedynamic and runtime linkage for lambda execution

## Common mistakes
- Writing large logic inside a lambda
- Ignoring checked exceptions and side effects

## Best practices
- Keep lambdas small and focused
- Use method references when readable

## Interview questions
- Difference between lambda and anonymous class?
- What is method reference?
- Why are lambdas possible only with functional interfaces?

## Related concepts
- Functional interfaces
- Streams
- Comparator