# L – Liskov Substitution Principle (LSP)

Child should be substitutable for parent

## Definition

Objects of a parent class should be replaceable with objects of its child classes without changing the correctness of the program.

## In simple terms:

If class B extends class A, wherever we use A, we should be able to use B without unexpected behavior.

This is one of the most misunderstood SOLID principles.

### Real-world example: Birds

Suppose we have a Bird parent class.

Initially, we assume every bird can fly.

But consider:

- Sparrow can fly.
- Eagle can fly.
- Penguin cannot fly.

# GO THROUGH BADE CODE

## Where does it violate LSP?

The problem is this inheritance relationship

```
public class Penguin extends Bird
```

- The parent class promises that every Bird can fly.
- But Penguin cannot fulfill that promise.

When we replace the parent reference with a Penguin object, the program breaks.

This violates LSP.

# GO THROUGH BETTER CODE

- We should separate bird characteristics from flying behavior.

## Important: LSP is deeper than inheritance

LSP is not just about avoiding exceptions.

A child class should preserve the behavioral contract of its parent.

## Interview takeaway:

- If inheritance forces a child class to implement behavior it cannot support, reconsider the inheritance hierarchy.
- Composition and smaller interfaces are often better alternatives.
