# Reflection

Reflection lets a program inspect and use classes, methods, fields, and constructors at runtime.

## Why it exists
- Supports frameworks and dependency injection
- Enables dynamic object creation
- Helps with testing and tooling

## Real-world analogy
A recruiter can inspect a candidate profile at runtime instead of knowing every detail in advance.

## Advantages
- Powerful runtime flexibility
- Useful for frameworks and metadata-driven systems
- Can access class structure dynamically

## Disadvantages
- Slower than direct calls
- Can break encapsulation if overused
- Harder to maintain

## Memory behavior
- Reflection still works with real heap objects and class metadata

## JVM behavior
- The JVM exposes class metadata to reflection APIs through Class objects

## Common mistakes
- Using reflection for simple logic
- Ignoring security and performance impact

## Best practices
- Use reflection only when necessary
- Prefer explicit code for normal application logic

## Interview questions
- What is Class<?>?
- Why is reflection slower?
- How do frameworks use reflection?

## Related concepts
- Class loading
- Annotations
- Dependency injection