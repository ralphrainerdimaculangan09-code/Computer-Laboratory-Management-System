# School Computer Laboratory Management System

A modular, console-based **Java application** developed for the **Object-Oriented Programming (OOP)** subject. The system helps manage school computer-laboratory equipment and registered users. It allows laboratory staff to register computers, register students and instructors, assign and release computers, record maintenance issues, complete maintenance, and view a laboratory summary.

Computer and user records are stored in text files so they can be loaded again when the application is run.

## Project Overview

The School Computer Laboratory Management System provides a simple menu-driven way to keep track of laboratory computers and their usage status. It helps organize computer records and user information while demonstrating key Object-Oriented Programming concepts in Java.

## Features

- Register and view laboratory computers.
- Register students and instructors.
- Assign an available computer to a registered user.
- Release a computer after use.
- Report a computer for maintenance and record the issue.
- Complete maintenance and return a computer to available status.
- View a summary of available, in-use, and maintenance computers.
- Load and save computer and user records between program runs.

## Technologies and Requirements

- **Programming Language:** Java
- **JDK:** Java Development Kit (JDK) 11 or later
- **Storage:** Text files
- **Optional IDE:** Visual Studio Code with the Extension Pack for Java

Check that Java and the Java compiler are installed:

```bash
java -version
javac -version
```

## UML Class Diagram

The diagram below illustrates the main classes and their relationships in the system.

![UML Class Diagram](screenshots/Computer%20Laboratory%20UML%20Class%20Diagram.png)

## Screenshots

The screenshots below are stored in the project's `screenshots/` folder. Keep the image files and this README in their existing relative locations so the images display correctly on GitHub.

### Main Menu
Choose an option from the menu.
![Save and Exit](screenshots/Screenshot%202026-12-02%20183617.png)

### Register a Computer
Register computers with unique IDs such as PC-01.
![Register Computer](screenshots/Screenshot%202026-12-02%20182812.png)

### Register a Student or Instructor
Register users with unique IDs and role STUDENT or INSTRUCTOR.

![Register User](screenshots/Screenshot%202026-12-02%20182915.png)

### Assign a Computer
Assign an available computer using its computer ID and a registered user ID.

![Assign Computer](screenshots/Screenshot%202026-12-02%20183455.png)

### Release a Computer
Release a computer when the user has finished.

![Release Computer](screenshots/Screenshot%202026-12-02%20183534.png)

### Report a Computer for Maintenance
Record a maintenance issue for an available computer. Complete maintenance to return it to the available list.

![Report Maintenance](screenshots/Screenshot%202026-12-02%20183727.png)

### Save and Exit
Choose 0 to save and exit.

![Main Menu](screenshots/Screenshot%202026-12-02%20183814.png)

## How to Run the Program

### Option 1: Windows

1. Download or clone the repository.
2. Extract the project ZIP file if you downloaded it as a ZIP.
3. Open the `School-Computer-Lab-Management-System` folder.
4. Double-click `run.bat`.

You can also run the script from a terminal opened in the project folder:

```bat
run.bat
```

### Option 2: macOS or Linux

Open a terminal in the project folder and run:

```bash
chmod +x run.sh
./run.sh
```

### Option 3: Compile and Run Manually

Run these commands from the project root directory:

```bash
javac -d out src/*.java
java -cp out Main
```

Run the application from the project root so it can access the `data/` directory.

## How to Use the System

1. Run the application using one of the methods above.
2. Select an option from the main menu.
3. Register computers using unique computer IDs, such as `PC-01`.
4. Register users with unique IDs and select the appropriate role: `STUDENT` or `INSTRUCTOR`.
5. Assign an available computer using its computer ID and a registered user ID.
6. Release the computer when the user has finished using it.
7. Report a computer for maintenance when an issue occurs.
8. Complete maintenance when the computer is ready to be used again.
9. View the laboratory summary to check computer statuses.
10. Select `0` to save the records and exit the application.

## Object-Oriented Programming Concepts

| OOP Concept | How It Is Used |
|---|---|
| Encapsulation | `Computer` and `LabUser` keep their fields private and provide methods for controlled access and updates. |
| Abstraction | `LabUser` is an abstract base class, and `Repository<T>` defines common repository operations. |
| Inheritance | `Student` and `Instructor` extend `LabUser`. |
| Polymorphism | The application and user repository use `LabUser` references to work with both student and instructor objects. |
| Interfaces | `ComputerRepository` and `UserRepository` implement the generic `Repository<T>` interface. |

The project also uses enums, collections, file handling, and exception handling.

## Class Responsibilities

| Class | Responsibility |
|---|---|
| `Main` | Entry point of the application. |
| `LabApplication` | Handles the console menu, user input, and output. |
| `LabService` | Applies laboratory rules and coordinates repository operations. |
| `LabManager` | Provides laboratory management functionality. |
| `LabUser` | Abstract base class for registered users. |
| `Student` | Represents a student user. |
| `Instructor` | Represents an instructor user. |
| `Computer` | Represents a computer and its assignment and maintenance state. |
| `ComputerStatus` | Defines the valid computer statuses. |
| `Repository<T>` | Defines the generic repository contract. |
| `ComputerRepository` | Manages computer records. |
| `UserRepository` | Manages user records. |

## Project Structure

```text
School-Computer-Lab-Management-System/
├── data/
│   ├── computers.txt
│   └── users.txt
├── docs/
│   └── UML-Diagram.mmd
├── screenshots/
│   ├── SAMPLE_OUTPUT.txt
│   ├── Screenshot 2026-12-02 182812.png
│   ├── Screenshot 2026-12-02 182915.png
│   ├── Screenshot 2026-12-02 183455.png
│   ├── Screenshot 2026-12-02 183534.png
│   ├── Screenshot 2026-12-02 183617.png
│   ├── Screenshot 2026-12-02 183727.png
│   └── Screenshot 2026-12-02 183814.png
├── src/
│   ├── Main.java
│   ├── LabApplication.java
│   ├── Computer.java
│   ├── ComputerRepository.java
│   ├── ComputerStatus.java
│   ├── Instructor.java
│   ├── LabManager.java
│   ├── LabService.java
│   ├── LabUser.java
│   ├── Repository.java
│   ├── Student.java
│   └── UserRepository.java
├── .gitignore
├── README.md
├── run.bat
└── run.sh
```

## Data Storage

The application stores data in text files inside the `data/` directory:

- `computers.txt` stores computer records.
- `users.txt` stores registered user records.

The application loads saved records when it starts and saves records when the save-and-exit option is selected. Keep the `data/` directory in the project folder.

## Developers

- **Ray Kristopher V. Matic**
- **Ralph Rainer B. Dimaculangan**
- **Ivan Christopher F. Falcunit**
- **Justin M. Fondevilla**

## Limitations

- The application uses a console-based interface.
- Data is stored in text files rather than a database.
- The project is intended as an educational OOP application, not a production laboratory-management platform.

## Future Improvements

- Add administrator login and access permissions.
- Record dates and times for computer assignments and maintenance.
- Integrate a database such as MySQL or SQLite.
- Add search and filtering features.
- Create a graphical user interface using Java Swing or JavaFX.

---
