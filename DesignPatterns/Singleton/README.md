# Singleton

Singleton ensures that a class has only one instance and provides a global access point to it.

## Why it exists
- Controls shared resources
- Prevents duplicate instances
- Useful for configuration and logging services

## Real-world analogy
A company payroll system usually has one central policy manager.

## Advantages
- Controlled shared access
- Reduced resource duplication
- Easy to locate the instance

## Disadvantages
- Can become a hidden global state
- Harder to test if poorly designed

## Memory behavior
- One instance is created and reused across the application

## JVM behavior
- Class loading and synchronization affect singleton safety

## Common mistakes
- Unsafe lazy initialization
- Making the instance publicly mutable

## Best practices
- Prefer enum singleton or safe lazy initialization
- Keep the singleton focused

## Interview questions
- How do you make singleton thread-safe?
- Eager vs lazy singleton?
- Why is enum singleton recommended?

## Related concepts
- Static
- Thread safety
- Factory