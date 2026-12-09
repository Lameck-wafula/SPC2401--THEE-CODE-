# KYUCampusGrade – Performance Report

## 1. Introduction

This report evaluates the performance of the KYUCampusGrade distributed grade management system under different workloads.

## 2. Objectives

- Measure request processing time.
- Evaluate concurrent request handling.
- Compare local and remote execution.
- Identify performance bottlenecks.
- Check for lost updates and deadlocks.

## 3. Testing Configuration

| Parameter | Configuration |
|---|---|
| Programming Language | Java 21 |
| Build Tool | Apache Maven |
| Communication | Java RMI |
| Worker Threads | 1, 2, 4, 8, 16 |
| Concurrent Clients | At least 20 |

## 4. Performance Measurements

The following measurements will be collected:

- Total execution time.
- Average response time.
- Throughput (requests per second).
- Successful and failed requests.
- Resource utilisation where measurable.

## 5. Results

| Worker Threads | Execution Time (ms) | Throughput (requests/sec) |
|---|---|---|
| 1 | Pending | Pending |
| 2 | Pending | Pending |
| 4 | Pending | Pending |
| 8 | Pending | Pending |
| 16 | Pending | Pending |

## 6. Local vs Remote Comparison

Local execution and remote RMI execution will be compared using equivalent workloads.

Network communication overhead will be considered when interpreting the results.

## 7. Graphs

Performance graphs will be added after collecting actual measurements.

## 8. Observations

Findings about scalability, response times, concurrency and system limitations will be recorded here.

## 9. Conclusion

The final report will summarise the system's performance and identify possible improvements.