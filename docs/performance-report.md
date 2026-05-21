# JMeter Performance Report

## Test Plan

The JMeter test plan is stored at `src/test/jmeter/bank-system-performance.jmx`.

The plan simulates concurrent users performing:

- Deposit operations
- Withdraw operations
- Transfer operations

Default load model:

- 30 concurrent users
- 10-second ramp-up
- 20 iterations per user

## Execution

Run the JMeter test plan through Maven:

```bash
mvn verify -Pperformance
```

JMeter writes raw result files under `target/jmeter/results/`. If HTML report generation is enabled by the local JMeter Maven plugin runtime, the rendered dashboard is written under `target/jmeter/reports/`.

## Latest Execution Results

Last verified run: 2026-05-21

Command:

```bash
mvn verify -Pperformance
```

Summary:

| Metric | Result |
| --- | ---: |
| Total samples | 1,801 |
| Average response time | 0.26 ms |
| Minimum response time | 0 ms |
| Maximum response time | 19 ms |
| Throughput | 185.52 operations/sec |
| Error rate | 0.00% |

Sampler detail:

| Sampler | Samples | Average response time | Maximum response time | Error rate |
| --- | ---: | ---: | ---: | ---: |
| Create in-memory accounts | 1 | 19.00 ms | 19 ms | 0.00% |
| Deposit | 600 | 0.23 ms | 9 ms | 0.00% |
| Withdraw | 600 | 0.25 ms | 7 ms | 0.00% |
| Transfer | 600 | 0.27 ms | 3 ms | 0.00% |

## Metrics Explained

| Metric | Meaning |
| --- | --- |
| Average response time | Mean sampler duration across deposit, withdraw, and transfer requests |
| Throughput | Number of completed operations per second |
| Error rate | Percentage of failed samplers |

## Acceptance Notes

The latest execution completed with 0.00% errors. The plan keeps account balances valid during normal execution, so future runs should also stay error-free unless the workload or account setup changes.
