# Static

Static members belong to the class itself rather than to individual objects.

## Why it exists
- Shares common data across all objects
- Supports utility methods and class-wide state
- Helps represent behavior that is not object-specific

## Real-world analogy
A company policy applies to all employees, not just one employee.

## Advantages
- Saves memory for shared state
- Easy access through the class name
- Useful for utilities and constants

## Disadvantages
- Shared mutable state can cause bugs
- Overuse can break object-oriented design

## Memory behavior
- Static fields are associated with the class metadata area
- Instance fields live on the heap inside each object

## JVM behavior
- Static block runs once when the class loads
- Static members are resolved before object creation

## Common mistakes
- Using static for everything
- Sharing mutable state without synchronization

## Best practices
- Use static for constants and pure utilities
- Keep static mutable state minimal

## Interview questions
- What is the execution order of static block, constructor, and instance block?
- Why are static methods not overridden?
- Can static methods access instance variables?

## Related concepts
- Class loading
- Memory model
- Final