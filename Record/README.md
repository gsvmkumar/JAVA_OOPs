# Record

A record is a compact data carrier type introduced to reduce boilerplate for immutable-like data structures.

## Why it exists
- Removes repetitive getters, equals, hashCode, and toString code
- Encourages value-based design
- Makes data objects concise

## Real-world analogy
A ticket booking receipt mainly carries structured data such as booking id, passenger name, and seat number.

## Advantages
- Less boilerplate
- Readable and consistent
- Good for DTOs and value objects

## Disadvantages
- Not ideal when heavy mutable behavior is needed
- Custom inheritance is limited

## Memory behavior
- Record instances are still heap objects
- Their state is stored in final components

## JVM behavior
- The compiler generates canonical methods and metadata for records

## Common mistakes
- Using records for mutable domain objects
- Expecting records to behave like classes with full inheritance freedom

## Best practices
- Use records for immutable data transfer
- Keep behavior minimal and value-focused

## Interview questions
- How is a record different from a class?
- Are record fields final?
- Can a record have methods and constructors?

## Related concepts
- Immutability
- Data transfer objects
- Final fields