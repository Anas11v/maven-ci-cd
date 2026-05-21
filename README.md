# Bank System Testing Project

This project implements a small Bank Management System and a Maven-only validation pipeline for unit testing, integration testing, code coverage, code quality, and performance-test assets.

## Project Overview

The application contains three core classes:

- `BankAccount`: owns account balance rules for deposits and withdrawals.
- `BankRepository`: stores accounts in memory.
- `BankService`: coordinates account creation, deposits, withdrawals, and transfers.

The implementation adds input validation and clearer error handling around the provided project skeleton so the test suite can validate both successful and failure paths.

## Maven Pipeline

Run the required pipeline from the project root:

```bash
mvn clean compile
mvn test
mvn verify
mvn spotbugs:check
mvn package
```

The optional JMeter profile is also Maven-driven:

```bash
mvn verify -Pperformance
```

## Reports

- JaCoCo coverage report: `target/site/jacoco/index.html`
- Coverage summary: `docs/coverage-report.md`
- SpotBugs XML report: `target/spotbugsXml.xml`
- SpotBugs summary: `docs/spotbugs-report.md`
- JMeter results: `target/jmeter/results/`
- Test case document: `docs/test-cases.xlsx`
- Performance report notes: `docs/performance-report.md`

## Coverage Targets

The Maven build enforces the assignment thresholds:

- Minimum 80% instruction coverage
- Minimum 70% branch coverage

## Repository Structure

```text
src/main/java/com/bank/          Application source code
src/test/java/com/bank/          Unit and integration tests
src/test/jmeter/                 Apache JMeter test plan
docs/                            Test case document and project notes
pom.xml                          Maven build and quality configuration
```
