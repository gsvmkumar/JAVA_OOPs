# Association

Association is a relationship where one object knows about or uses another object.

## Why it exists
- Models real relationships between domain objects
- Helps reuse existing classes
- Reflects how systems work in reality

## Real-world analogy
A teacher and a student are related, but each can exist independently.

## Advantages
- Simple and natural modeling
- Encourages reuse
- Helps represent one-to-one, one-to-many, many-to-one, and many-to-many relationships

## Disadvantages
- Relationship ownership can become unclear
- Can be too loose if not documented

## Memory behavior
- Objects stay separate in heap memory
- One object usually stores a reference to another object

## JVM behavior
- Only references are stored; the JVM does not merge unrelated object lifecycles

## Common mistakes
- Confusing association with composition
- Assuming every relationship is strong ownership

## Best practices
- Choose the weakest relationship that is correct
- Model direction and cardinality clearly

## Interview questions
- What is association?
- Difference between association and aggregation?
- Difference between association and composition?
- What is bidirectional association?

## Related concepts
- Aggregation
- Composition
- Has-A relationship