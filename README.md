# KYUCampusGrade

## Distributed Operating Systems Project

**Unit:** SPC 2401

KYUCampusGrade is a distributed student grade management system developed using Java RMI and Apache Maven.

## Project Features

- Remote communication between lecturers and students.
- Submission and retrieval of student marks.
- Student subscriptions to grade notifications.
- Automatic notifications when marks are published.
- Lease-based subscription management.
- Concurrent request processing.
- Error handling and failure logging.
- Support for multiple clients.

## Technologies Used

- Java 21
- Java RMI
- Apache Maven
- JUnit 5
- Visual Studio Code
- Git and GitHub

## Project Structure

```text
kyucampusgrade/
│
├── src/
│   ├── main/java/com/kyu/campusgrade/
│   └── test/java/com/kyu/campusgrade/
│
├── docs/
├── evidence/
├── target/
├── pom.xml
├── README.md
└── TEAM.md
```

## Requirements

- JDK 21
- Apache Maven 3.10.1
- Visual Studio Code (optional)

## Compilation

Open the terminal in the project directory and run:

```bash
mvn clean compile
```

## Running Tests

```bash
mvn test
```

## Running the Server

Open `GradeServer.java` in VS Code and run its main method.

Alternatively, use the appropriate Maven execution command configured for the project.

## Running the Clients

Start the server first.

In separate terminals, start `StudentClient.java` first, then run
`LecturerClient.java` to submit and publish marks. The student client displays
the current mark, subscribes to publication notifications, and stays running.
Press Enter in the student client terminal to unsubscribe and exit.

Ensure both clients can connect to the running server.

## Testing

The project includes tests for:

- Mark validation.
- Grade service operations.
- Server and client structure.
- Concurrent task execution.

Further integration and performance testing will be documented as implementation progresses.

## Project Team

See [TEAM.md](TEAM.md).

## Course

Distributed Operating Systems – SPC 2401