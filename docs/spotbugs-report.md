# SpotBugs Report

Last verified run: 2026-05-21

Command:

```bash
mvn spotbugs:check
```

Final result:

| Metric | Result |
| --- | ---: |
| Bug instances | 0 |
| Errors | 0 |

Fix applied during quality review:

| Issue | Resolution |
| --- | --- |
| `CT_CONSTRUCTOR_THROW` on `BankAccount` constructor validation | Marked the small domain classes as `final`, which removes the finalizer-attack inheritance concern and matches the project design. |

SpotBugs currently reports no errors or warnings.
