# KYUCampusGrade – Test Report

## 1. Introduction

This document records the testing activities for the KYUCampusGrade distributed grade management system.

## 2. Testing Objectives

- Verify correct mark submission and retrieval.
- Validate student and lecturer operations.
- Test invalid marks and unknown students.
- Verify remote communication using Java RMI.
- Test subscriptions and notifications.
- Evaluate concurrent request handling.
- Examine system behaviour during network failures.

## 3. Test Cases

| Test ID | Test Description | Expected Result |
|---|---|---|
| TC01 | Submit valid marks | Marks accepted |
| TC02 | Submit marks above 100 | Request rejected |
| TC03 | Submit negative marks | Request rejected |
| TC04 | Submit zero marks | Accepted |
| TC05 | Submit maximum marks (100) | Accepted |
| TC06 | Retrieve existing student marks | Correct marks returned |
| TC07 | Retrieve marks for unknown student | Appropriate error returned |
| TC08 | Subscribe to notifications | Subscription registered |
| TC09 | Unsubscribe from notifications | Subscription removed |
| TC10 | Publish marks | Subscribers notified |
| TC11 | Expired subscription | Listener no longer receives notifications |
| TC12 | Multiple concurrent requests | Requests handled correctly |
| TC13 | Offline student listener | Server continues operating |
| TC14 | Duplicate request ID | Duplicate submission prevented |
| TC15 | Server unavailable | Remote failure handled gracefully |

## 4. Testing Methods

### Unit Testing
JUnit tests will verify individual classes and methods.

### Integration Testing
The server, lecturer client and two student clients will be tested together.

### Concurrency Testing
At least 20 concurrent clients will be used to examine simultaneous requests.

### Fault Tolerance Testing
Tests will examine server shutdown, offline listeners, network delays and remote communication failures.

### Performance Testing
Performance will be compared using 1, 2, 4, 8 and 16 worker threads.

## 5. Test Results

Actual results, pass/fail status and observations will be recorded after executing the tests.

## 6. Defects and Limitations

Identified defects, limitations and corrective actions will be documented here.

## 7. Conclusion

The final testing results will establish whether the system meets the required functional, reliability and performance objectives.