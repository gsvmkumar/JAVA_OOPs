# Enum

An enum is a special Java type used to define a fixed set of named constants.

## Why it exists
- Improves type safety
- Makes code more readable
- Allows rich behavior on constants

## Real-world analogy
An order status can be only one of a few allowed states such as NEW, PAID, or SHIPPED.

## Advantages
- Strongly typed constants
- Built-in support for switch, EnumSet, and EnumMap
- Can contain fields and methods

## Disadvantages
- Not ideal for open-ended categories
- Changing enum values can affect serialized data and switch logic

## Memory behavior
- Enum constants are singletons created once per enum class loading

## JVM behavior
- The JVM initializes enum constants during class loading

## Common mistakes
- Using strings where enums are safer
- Adding too much business logic into enums

## Best practices
- Use enums for fixed categories
- Keep behavior small and coherent

## Interview questions
- Why are enums better than constants?
- Can enums have constructors?
- What is EnumSet?
- Can enum implement interfaces?

## Related concepts
- Singleton behavior
- Switch statements
- Type safety