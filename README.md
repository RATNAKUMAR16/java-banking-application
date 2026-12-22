# Java Banking Application (Learning Simulation)

A small account ledger using integer cents with validated deposit and withdrawal operations.

## Objective
Practice Java classes, state validation, and safe currency representation.

## Technologies Used
Java 17+ standard library.

## Requirements
JDK 17+.

## Working Principle
Balance is stored as nonnegative `long` cents; transactions must be positive, and withdrawals cannot exceed the balance. This is not a financial service.

## Implementation
`src/Account.java` contains ledger operations; `src/Main.java` demonstrates them; `tests/SmokeTest.java` covers accepted and rejected transactions.

## Execution Instructions
`javac -d out src/*.java tests/SmokeTest.java && java -ea -cp out SmokeTest`; demo: `java -cp out Main`.

## Circuit Diagram
Not applicable: software-only simulation.

## Results and Output
The demo uses a hard-coded synthetic account state, not real financial data.

## Applications
Learning transaction invariants and integer-based currency handling.

## Future Improvements
Add immutable transaction history and persistence with reconciliation.
