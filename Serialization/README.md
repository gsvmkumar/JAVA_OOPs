# Serialization

Serialization converts an object into a stream of bytes so it can be stored or transferred.

## Why it exists
- Saves objects to files or networks
- Supports distributed systems and persistence
- Enables object transport

## Real-world analogy
A parcel is packed for delivery, then unpacked at the destination.

## Advantages
- Easy persistence of object graphs
- Useful for caching and messaging

## Disadvantages
- Can be fragile across versions
- Security risks if used carelessly
- Not always the best persistence format

## Memory behavior
- The object is transformed from live heap state into byte stream data

## JVM behavior
- ObjectOutputStream and ObjectInputStream handle serialization and deserialization

## Common mistakes
- Forgetting serialVersionUID
- Serializing sensitive data accidentally
- Marking required fields transient by mistake

## Best practices
- Use transient for sensitive or derived data
- Keep serializable classes stable

## Interview questions
- What is serialVersionUID?
- What does transient do?
- What is custom serialization?

## Related concepts
- Object streams
- Persistence
- Transient fields