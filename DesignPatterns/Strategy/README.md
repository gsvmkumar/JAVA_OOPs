# Strategy

Strategy lets you define a family of interchangeable algorithms and switch them at runtime.

## Why it exists
- Avoids large if-else chains
- Supports runtime behavior selection
- Makes code open for extension

## Real-world analogy
A delivery app can choose bike, car, or truck routing depending on package size.

## Advantages
- Flexible behavior
- Cleaner code than condition-heavy logic
- Easy to test each strategy separately

## Disadvantages
- More classes or lambdas may be needed
- Overkill for tiny cases

## Memory behavior
- Strategy objects are typically lightweight behavior holders

## JVM behavior
- The selected strategy is invoked polymorphically at runtime

## Common mistakes
- Using strategy when there are only one or two cases
- Mixing strategy with business state too heavily

## Best practices
- Isolate algorithms behind a common contract
- Keep strategies small and cohesive

## Interview questions
- What problem does strategy solve?
- Strategy vs state pattern?
- How does strategy support OCP?

## Related concepts
- Polymorphism
- Lambda
- Dependency injection