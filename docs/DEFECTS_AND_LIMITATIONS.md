# KYUCampusGrade – Defects and Limitations

## 1. Introduction

This document records defects, technical limitations and improvements identified during the development and testing of KYUCampusGrade.

## 2. Defect Register

| Defect ID | Description | Severity | Status |
|---|---|---|---|
| D001 | To be identified during testing | Pending | Open |
| D002 | To be identified during testing | Pending | Open |
| D003 | To be identified during testing | Pending | Open |

## 3. Potential System Limitations

The following areas require evaluation:

1. Network interruptions may affect remote communication.
2. Unreachable student clients may fail to receive notifications.
3. Expired subscriptions require proper lease management.
4. High numbers of concurrent requests may affect response times.
5. Server failure may interrupt active client operations.
6. Network delays may increase remote method response times.

## 4. Fault Handling

The system should:

- Handle RemoteExceptions.
- Avoid blocking the server during notification callbacks.
- Remove or skip unreachable listeners.
- Support appropriate retry mechanisms.
- Record failures with timestamps.
- Prevent duplicate mark submissions through request IDs.

## 5. Improvements

Potential improvements include:

- Better monitoring and logging.
- Improved network failure recovery.
- More efficient thread management.
- Stronger validation and error reporting.

## 6. Final Observations

Actual defects and limitations will be updated using evidence collected during implementation and testing.

No defect will be marked as resolved without verification.