# KYUCampusGrade – Testing Guide

## 1. Purpose

This folder contains supplementary testing documentation for the KYUCampusGrade project.

Executable JUnit tests are maintained separately under:

src/test/java/com/kyu/campusgrade/

## 2. Required Testing

The project should cover at least the following areas:

### Functional Testing
- Valid mark submissions.
- Invalid marks, including values above 100.
- Negative marks.
- Unknown student records.
- Mark retrieval.

### Subscription Testing
- Student subscription.
- Subscription renewal.
- Unsubscription.
- Lease expiration.
- Mark publication notifications.

### Integration Testing
- Start the RMI server.
- Connect a lecturer client.
- Connect two student clients.
- Submit and publish marks.
- Verify student notifications.

### Concurrency Testing
- Test at least 20 concurrent clients.
- Check for lost updates.
- Check for deadlocks.
- Verify thread safety.

### Fault Tolerance Testing
- Server shutdown during a remote call.
- Offline student listeners.
- Network delays.
- Remote communication failures.

### Performance Testing
Compare local and remote execution using:

1, 2, 4, 8 and 16 worker threads.

## 3. Evidence

Record actual test results, screenshots, execution times and observations in the evidence folder.

## 4. Reporting

Document defects, limitations and test outcomes in:

docs/TEST_REPORT.md

docs/PERFORMANCE_REPORT.md