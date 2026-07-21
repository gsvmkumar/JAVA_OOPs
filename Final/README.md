# Final

Final prevents reassignment, override, or extension depending on where it is used.

## Why it exists
- Protects critical values and APIs
- Helps create immutable and safe designs
- Prevents accidental modification

## Real-world analogy
A sealed exam paper cannot be changed after printing.

## Advantages
- Safer code
- Better thread-safety when used well
- More predictable behavior

## Disadvantages
- Less flexibility
- Can make testing or extension harder if overused

## Memory behavior
- Final references still point to heap objects
- Final fields can help with immutability when objects are designed correctly

## JVM behavior
- The JVM and compiler can apply optimizations to final values in some cases

## Common mistakes
- Thinking final makes an object deeply immutable by itself
- Confusing final reference with immutable object

## Best practices
- Use final for constants, method parameters, and immutable references
- Prefer final fields in value objects

## Interview questions
- Difference between final, finally, and finalize?
- Can a final reference point to a mutable object?
- Why are blank final variables useful?

## Related concepts
- Immutability
- Encapsulation
- Static constants