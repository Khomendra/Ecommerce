# Git Workflow

## Rule

Commit and push after each completed module or meaningful feature slice.

## Suggested Branching

For practice, keep the branch model simple:

```text
main
feature/foundation
feature/product-service
feature/cart-service
feature/order-service
feature/react-ui
```

## Commit Examples

```bash
git commit -m "Add ecommerce platform foundation docs"
git commit -m "Add discovery server skeleton"
git commit -m "Implement product service CRUD APIs"
git commit -m "Add product service unit tests"
```

## When To Push

Push when one of these is true:

- A module skeleton is created and builds successfully.
- A business feature is implemented and tested.
- Documentation for a major design area is completed.
- Docker or infrastructure setup changes are verified.

## Before Every Commit

```bash
git status
mvn test
```

When the React app is added:

```bash
npm test
npm run build
```

