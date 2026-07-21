# Functional Interface

A functional interface has exactly one abstract method and is designed for lambda expressions and method references.

## Why it exists
- Enables concise behavior passing
- Supports lambdas in Java
- Works well with modern APIs

## Real-world analogy
A single-button action like a checkout confirmation is a single responsibility trigger.

## Advantages
- Compact syntax with lambdas
- Good for behavior injection
- Works with streams and callbacks

## Disadvantages
- Not suitable for complex contracts
- Can become too abstract if overused

## Memory behavior
- Interface type is metadata; lambda instances may be generated as lightweight runtime objects

## JVM behavior
- Lambda bodies are linked via invokedynamic and runtime support

## Common mistakes
- Adding multiple abstract methods by accident
- Using functional interfaces for heavy object models

## Best practices
- Keep the SAM small and focused
- Use built-in functional interfaces when appropriate

## Interview questions
- What is a SAM interface?
- Why is @FunctionalInterface useful?
- Difference between Predicate, Consumer, Supplier, and Function?

## Related concepts
- Lambda expressions
- Streams
- Method references