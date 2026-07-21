# Access Modifiers

Access modifiers control the visibility of classes, methods, and fields.

## Why it exists
- Protects sensitive implementation details
- Shapes class boundaries
- Helps build clean APIs

## Real-world analogy
A company has public information, internal information, and private salary records.

## Advantages
- Better encapsulation
- Clear visibility rules
- Safer code structure

## Disadvantages
- Can be confusing across packages and inheritance
- Over-restrictive access may reduce reuse

## Memory behavior
- Access modifiers do not change where data lives
- They only control who can reach the data

## JVM behavior
- The compiler and runtime enforce visibility rules

## Common mistakes
- Exposing fields as public
- Confusing protected with package-private

## Best practices
- Use the most restrictive access that still works
- Expose behavior rather than fields

## Interview questions
- What is the difference between private and protected?
- Can default access be used across packages?
- How does protected behave in inheritance?

## Related concepts
- Encapsulation
- Packages
- Inheritance