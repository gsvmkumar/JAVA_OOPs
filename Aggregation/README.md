# Aggregation

Aggregation is a weak HAS-A relationship where the child object can live independently of the parent object.

## Why it exists
- Models shared ownership or usage
- Allows object reuse across multiple parents
- Prevents unnecessary lifecycle coupling

## Real-world analogy
A department has employees, but employees can exist even if the department changes.

## Advantages
- Flexible design
- Reusable child objects
- Better lifecycle independence

## Disadvantages
- Less strict ownership
- Can be misunderstood as composition

## Memory behavior
- Parent stores a reference to the child object
- Child object can be reused elsewhere on the heap

## JVM behavior
- Garbage collection does not depend on the parent once the child has another live reference

## Common mistakes
- Destroying the child when the parent goes away
- Mixing up weak and strong ownership

## Best practices
- Use aggregation when lifecycles are independent
- Document ownership clearly

## Interview questions
- What is HAS-A relationship?
- How is aggregation different from composition?
- Give a real example of aggregation

## Related concepts
- Association
- Composition