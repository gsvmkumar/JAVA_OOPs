# Wrapper Classes

Wrapper classes convert primitives into objects and provide utility methods around them.

## Why it exists
- Needed for collections and generics
- Gives utility methods for parsing and comparison
- Supports object-based APIs

## Real-world analogy
A primitive value is like a loose coin, while a wrapper class is like a coin placed in a labeled wallet.

## Advantages
- Works with generics and collections
- Provides useful helper methods
- Supports null values

## Disadvantages
- Extra object overhead
- Autoboxing can hide performance costs

## Memory behavior
- Wrapper objects live on the heap
- Cached wrappers may be reused for some values

## JVM behavior
- Integer cache and boxing/unboxing can affect performance and identity checks

## Common mistakes
- Using == to compare wrapper values
- Ignoring null before unboxing

## Best practices
- Use primitives when performance matters
- Use wrappers when object behavior is required

## Interview questions
- What is autoboxing and unboxing?
- Why is Integer caching important?
- Difference between parseInt and valueOf?

## Related concepts
- Collections
- Generics
- Primitive types