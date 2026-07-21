# Memory Model

Java memory model concepts explain how objects, references, and class data are organized and accessed.

## Why it exists
- Helps understand performance and garbage collection
- Explains object lifecycle and reference behavior
- Makes debugging easier

## Real-world analogy
A library has shelves, tables, and catalog records that serve different purposes.

## Advantages
- Better debugging
- Better performance reasoning
- Helps avoid memory leaks

## Disadvantages
- Abstract topic for beginners
- Often misunderstood without examples

## Memory behavior
- Stack stores method frames and local references
- Heap stores objects
- Method area/metaspace stores class metadata
- String pool stores shared string literals and interned strings

## JVM behavior
- GC reclaims unreachable heap objects
- Class loading creates metadata before object use

## Common mistakes
- Confusing reference variable memory with object memory
- Assuming all strings always create new heap objects

## Best practices
- Know where each variable lives
- Prefer short-lived references when possible

## Interview questions
- Stack vs heap?
- What is the string pool?
- What does intern() do?
- How does GC work at a high level?

## Related concepts
- Object creation
- Static memory
- Garbage collection