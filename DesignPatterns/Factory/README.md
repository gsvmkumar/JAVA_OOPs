# Factory

Factory centralizes object creation and hides the construction logic from the caller.

## Why it exists
- Simplifies object creation
- Decouples client code from concrete classes
- Makes code easier to extend

## Real-world analogy
A vehicle showroom gives you a ready-made vehicle type based on your request.

## Advantages
- Cleaner client code
- Easier to swap implementations
- Improves maintainability

## Disadvantages
- Adds an extra layer
- Can become complex if too many variants exist

## Memory behavior
- Factory still creates heap objects; the difference is who controls creation

## JVM behavior
- Dynamic dispatch still applies to the created concrete object

## Common mistakes
- Making factory methods too broad
- Hiding too many business rules in one factory

## Best practices
- Use a factory when construction varies by type
- Keep the API simple

## Interview questions
- Factory method vs abstract factory?
- Why use a factory instead of new?
- How does factory support SOLID?

## Related concepts
- Polymorphism
- Dependency injection