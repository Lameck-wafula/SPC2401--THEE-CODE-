# KYUCampusGrade – Implementation Report

## 1. Introduction

KYUCampusGrade is a distributed student grade management system developed for SPC 2401 – Distributed Operating Systems.

The system uses Java Remote Method Invocation (RMI) to support communication between lecturers and students across distributed clients.

## 2. System Architecture

The system follows a client-server architecture.

### Main Components

- Grade Server: Provides remote grade management services.
- Lecturer Client: Allows lecturers to submit and publish marks.
- Student Client: Allows students to retrieve marks and subscribe to notifications.
- Grade Service: Defines remote operations.
- Mark Store: Manages stored mark records.
- Student Listener: Receives notifications when marks are published.

## 3. Implementation Technologies

| Technology | Purpose |
|---|---|
| Java 21 | Application development |
| Java RMI | Distributed communication |
| Apache Maven | Project and dependency management |
| JUnit 5 | Automated testing |
| GitHub | Version control and collaboration |

## 4. Implementation Requirements

### 4.1 RMI Communication

The system implements remote interfaces, serialisable data classes, an RMI registry, and lecturer and student clients.

### 4.2 Subscriptions and Notifications

Student clients can subscribe to mark notifications.

Subscriptions use leases to manage their validity.

The server notifies subscribed clients when marks are published.

### 4.3 Concurrency

The system supports concurrent client requests.

Thread pools are used to manage requests and notifications.

Shared mark data is protected against concurrent modification.

Remote callbacks should not be executed while holding mark-store locks.

### 4.4 Fault Tolerance

The system handles remote communication failures using exception handling, timeouts and retry mechanisms.

Request IDs help prevent duplicate mark submissions.

Failure events are recorded with timestamps.

### 4.5 Project Organisation

The project uses Maven conventions and separates source code, tests, documentation and evidence.

## 5. Testing Strategy

Testing covers:

- Normal operations.
- Invalid mark submissions.
- Unknown students.
- Subscription and notification operations.
- Concurrent requests.
- Network failures.
- Performance comparisons.

## 6. GitHub Management

The project is maintained using GitHub with feature branches, reviewed pull requests and a version 1.0 release tag.

## 7. Implementation Status

Actual implementation status and supporting evidence will be updated as development progresses.

## 8. Conclusion

The implementation aims to provide a reliable distributed grade management system with remote communication, notification support, concurrency management and fault handling.