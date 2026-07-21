# Comparable

Comparable defines the natural ordering of a class through compareTo.

## Why it exists
- Allows objects to be sorted naturally
- Makes collections like TreeSet and sorting easier
- Encodes one primary ordering rule inside the class

## Real-world analogy
Students can be ranked naturally by marks.

## Advantages
- Clean built-in ordering
- Works well with sorting APIs
- Very readable for primary orderings

## Disadvantages
- Only one natural ordering can live inside the class
- May not fit all sorting needs

## Memory behavior
- compareTo uses object state but does not change the object itself

## JVM behavior
- Sorting algorithms call compareTo repeatedly during ordering

## Common mistakes
- Returning inconsistent comparison results
- Forgetting to keep compareTo consistent with equals

## Best practices
- Define a sensible natural order
- Keep comparison logic transitive and consistent

## Interview questions
- Difference between Comparable and Comparator?
- Why should compareTo be consistent with equals?
- What happens if compareTo returns zero?

## Related concepts
- Comparator
- Sorting
- Collections