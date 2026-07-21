# Composition

Composition is a strong HAS-A relationship where the child object depends on the parent object for its lifecycle.

## Why it exists
- Models ownership clearly
- Helps express strong domain boundaries
- Makes contained parts part of the whole

## Real-world analogy
A house owns its rooms; if the house is destroyed, the rooms do not exist independently in the model.

## Advantages
- Strong encapsulation of ownership
- Clear lifecycle control
- Better domain modeling for tightly bound parts

## Disadvantages
- Less reusable child objects
- Strong coupling between parent and child

## Memory behavior
- Child objects are created and managed inside the parent
- If the parent becomes unreachable, the composed parts also become unreachable

## JVM behavior
- Garbage collection reclaims the whole graph when nothing references the parent

## Common mistakes
- Using composition where aggregation is enough
- Exposing internal child objects too freely

## Best practices
- Use composition for tight ownership
- Keep composed objects private
- Create dependent parts inside the parent

## Interview questions
- What is the difference between aggregation and composition?
- Why is composition called strong HAS-A?
- Give a real example of composition

## Related concepts
- Association
- Aggregation