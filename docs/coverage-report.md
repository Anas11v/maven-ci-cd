# JaCoCo Coverage Report

Last verified run: 2026-05-21

Command:

```bash
mvn verify
```

Coverage thresholds enforced by Maven:

| Counter | Required | Actual |
| --- | ---: | ---: |
| Instruction coverage | 80% | 100.00% |
| Branch coverage | 70% | 93.75% |

Class-level summary:

| Class | Missed instructions | Covered instructions | Missed branches | Covered branches |
| --- | ---: | ---: | ---: | ---: |
| `com.bank.BankService` | 0 | 67 | 0 | 2 |
| `com.bank.BankAccount` | 0 | 85 | 1 | 13 |
| `com.bank.BankRepository` | 0 | 26 | 0 | 0 |

The generated HTML report is available after running `mvn verify` at `target/site/jacoco/index.html`.
