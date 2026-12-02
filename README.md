# School Computer Laboratory Management System

A modular, console-based Java application for managing school computer-laboratory equipment and registered users. Staff can register computers, register students and instructors, assign and release computers, record maintenance, and view a laboratory summary. Records are stored in text files.

## Features
- Register and list laboratory computers.
- Register students and instructors.
- Assign only available computers to registered users.
- Release computers after use.
- Report a computer for maintenance and record the issue.
- Mark a computer available after maintenance is completed.
- View totals for available, in-use, and maintenance computers.
- Load and save records between runs.

## Requirements
- JDK 11 or later
- Visual Studio Code with Extension Pack for Java (optional, for VS Code users)

Check Java:
```bash
java -version
javac -version
```

## Run the program

### VS Code
1. Extract the project ZIP.
2. In VS Code choose **File > Open Folder** and open the `School-Computer-Lab-Management-System` folder.
3. Open `src/Main.java`.
4. Click **Run** above `main`, or open the integrated terminal at the project root and use the manual commands below.

### Windows
Double-click `run.bat`, or run it from a terminal:
```bat
run.bat
```

### macOS / Linux
```bash
chmod +x run.sh
./run.sh
```

### Compile and run manually
Run these commands from the project root:
```bash
javac -d out src/*.java
java -cp out Main
```
Run from the project root because the application reads and writes files in `data/`.

## How to use
1. Choose an option from the menu.
2. Register computers with unique IDs such as `PC-01`.
3. Register users with unique IDs and role `STUDENT` or `INSTRUCTOR`.
4. Assign an available computer using its computer ID and a registered user ID.
5. Release a computer when the user has finished.
6. Record a maintenance issue for an available computer. Complete maintenance to return it to the available list.
7. Choose `0` to save and exit.

## OOP concepts demonstrated
| Concept | Implementation |
|---|---|
| Encapsulation | `Computer` and `LabUser` keep fields private and expose controlled methods. |
| Abstraction | `LabUser` is abstract and defines the common user contract; `Repository<T>` defines repository operations. |
| Inheritance | `Student` and `Instructor` extend `LabUser`. |
| Polymorphism | `UserRepository` and `LabService` work with `LabUser` references for both user types. |
| Interface | `ComputerRepository` and `UserRepository` implement `Repository<T>`. |
| Enum | `ComputerStatus` limits a computer to valid states. |
| Collections | `ArrayList` stores computer and user records. |
| File handling | Java NIO (`Path`, `Files`) loads and saves records. |
| Exception handling | File errors and malformed records are handled without abruptly stopping the application. |

## Class responsibilities
| Class | Responsibility |
|---|---|
| `Main` | Application entry point. |
| `LabApplication` | Console menu, input, and display. |
| `LabService` | Applies laboratory rules and coordinates repositories. |
| `LabUser` | Abstract base class for registered users. |
| `Student` | Student user type. |
| `Instructor` | Instructor user type. |
| `Computer` | Computer details, status, assignment, and maintenance state. |
| `ComputerStatus` | Valid computer states. |
| `Repository<T>` | Generic persistence contract. |
| `ComputerRepository` | Loads, saves, and finds computers. |
| `UserRepository` | Loads, saves, and finds users. |

## Project structure
```text
School-Computer-Lab-Management-System/
├── data/
│   ├── computers.txt       # created automatically when records are saved
│   └── users.txt           # created automatically when records are saved
├── docs/
│   └── UML-Diagram.mmd
├── screenshots/
│   └── SAMPLE_OUTPUT.txt
├── src/
│   ├── Main.java
│   ├── LabApplication.java
│   ├── LabService.java
│   ├── LabUser.java
│   ├── Student.java
│   ├── Instructor.java
│   ├── Computer.java
│   ├── ComputerStatus.java
│   ├── Repository.java
│   ├── ComputerRepository.java
│   └── UserRepository.java
├── .gitignore
├── README.md
├── run.bat
└── run.sh
```

## Data file format
The application writes UTF-8 text files in `data/`. Computer records use:
`computerId|description|status|assignedUserId|maintenanceNote`
User records use:
`role|userId|name`
Do not use the `|` character in IDs, names, descriptions, or maintenance notes.

## Sample output
See `screenshots/SAMPLE_OUTPUT.txt` for an example console session. Capture screenshots of your own actual run before submission.

## Known limitations
- Console interface; no graphical user interface.
- No password/login or role-based access control.
- File-based storage rather than a database.
- No date/time history for assignments or maintenance.
- Intended as an educational prototype, not a production asset-management system.

## Future improvements
- Add administrator authentication and user permissions.
- Add timestamps and a full assignment/maintenance history.
- Use SQLite or MySQL for persistent storage.
- Add search, filtering, and report export.
- Build a Java Swing or JavaFX interface.

## Team members and contributors
Replace this section with your actual team members, roles, and GitHub usernames. Do not submit placeholder names.
