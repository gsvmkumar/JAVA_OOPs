# Comparator

Comparator provides custom ordering logic outside the class.

## Why it exists
- Supports multiple sort orders
- Works when class cannot or should not implement Comparable
- Helps with ad-hoc sorting logic

## Real-world analogy
Employees can be sorted by salary, name, or department depending on the report.

## Advantages
- Flexible custom sorting
- Can be built inline with lambdas
- Supports multiple orderings easily

## Disadvantages
- More external logic to manage
- Can become verbose if overused

## Memory behavior
- Comparator objects are small behavioral objects; the actual sorted elements remain on the heap

## JVM behavior
- Sorting repeatedly invokes comparator logic during comparisons

## Common mistakes
- Writing inconsistent comparison logic
- Forgetting null handling when needed

## Best practices
- Use Comparator.comparing and method references where readable
- Keep comparison stable and clear

## Interview questions
- Why use Comparator instead of Comparable?
- What is chaining in comparator?
- How do lambdas simplify Comparator?

## Related concepts
- Comparable
- Sorting
- Lambdas