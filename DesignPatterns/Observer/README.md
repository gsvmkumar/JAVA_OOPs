# Observer

Observer defines a one-to-many dependency so that when one object changes, all dependents are notified automatically.

## Why it exists
- Supports event-driven design
- Helps decouple publishers and subscribers
- Useful for UI, messaging, and notifications

## Real-world analogy
When a newspaper publishes a new edition, all subscribed readers receive it.

## Advantages
- Loose coupling
- Easy to add new subscribers
- Natural fit for event systems

## Disadvantages
- Notification storms if misused
- Ordering and lifecycle can become tricky

## Memory behavior
- Subject keeps references to observers
- Observers remain reachable while subscribed

## JVM behavior
- Notifications are method calls dispatched at runtime

## Common mistakes
- Forgetting to unsubscribe
- Making notifications too heavy

## Best practices
- Keep observer updates lightweight
- Manage subscription lifecycle clearly

## Interview questions
- Where is observer used in real systems?
- Push vs pull model?
- Why does observer reduce coupling?

## Related concepts
- Event handling
- Publish-subscribe
- Callback