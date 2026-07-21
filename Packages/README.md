# Packages

Packages organize classes into namespaces for better modularity, access control, and reuse.

## Why it exists
- Avoids class name clashes
- Helps organize large applications
- Supports access control across package boundaries

## Real-world analogy
A library uses sections like science, history, and fiction to keep books organized.

## Advantages
- Better structure
- Reusable namespaces
- Easier maintenance

## Disadvantages
- Requires planning
- Package boundaries can confuse beginners

## Memory behavior
- Packages affect namespace organization, not where objects live
- Objects still live on the heap

## JVM behavior
- The class loader uses package and class names to locate bytecode

## Common mistakes
- Using the default package in large projects
- Importing too broadly

## Best practices
- Use meaningful package names
- Match package structure to domain or feature

## Interview questions
- Why should we avoid the default package?
- What is the difference between import and static import?
- How do packages affect access modifiers?

## Related concepts
- Access modifiers
- Module design