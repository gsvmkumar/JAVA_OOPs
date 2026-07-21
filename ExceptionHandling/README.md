# Exception Handling

Exception handling manages runtime problems in a controlled way so the program can recover or fail gracefully.

## Why it exists
- Prevents abrupt program termination
- Separates error flow from normal flow
- Makes failures visible and manageable

## Real-world analogy
A bank ATM shows a helpful message when the balance is insufficient instead of crashing.

## Advantages
- Safer applications
- Better debugging
- Cleaner control flow

## Disadvantages
- Overusing exceptions can hide design issues
- Can add overhead if used for normal logic

## Memory behavior
- Exceptions are objects on the heap
- Stack traces capture call stack state at the moment of failure

## JVM behavior
- The JVM searches up the call stack for a matching handler

## Common mistakes
- Catching generic Exception everywhere
- Swallowing exceptions silently
- Using exceptions for normal branching

## Best practices
- Catch specific exceptions
- Preserve context in custom exceptions
- Use try-with-resources for closeable resources

## Interview questions
- Difference between checked and unchecked exceptions?
- Why is finally used?
- What is try-with-resources?

## Related concepts
- Resource handling
- Custom exception
- Defensive programming