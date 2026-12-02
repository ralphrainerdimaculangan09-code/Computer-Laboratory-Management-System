
import java.util.List;
import java.util.Scanner;

public class LabApplication {

    private final Scanner scanner = new Scanner(System.in);

    private final ComputerRepository computers = new ComputerRepository();
    private final UserRepository users = new UserRepository();
    private final LabService service = new LabService(computers, users);

    public void run() {

        try (scanner) {
            computers.load();
            users.load();
            
            printHeader();
            
            boolean running = true;
            
            while (running) {
                
                printMenu();
                
                int choice = readInt("Select an option: ");
                
                System.out.println();
                
                switch (choice) {
                    
                    case 1 -> registerComputer();
                    
                    case 2 -> registerUser();
                    
                    case 3 -> showComputers();
                    
                    case 4 -> showUsers();
                    
                    case 5 -> assignComputer();
                    
                    case 6 -> releaseComputer();
                    
                    case 7 -> reportMaintenance();
                    
                    case 8 -> finishMaintenance();
                    
                    case 9 -> showSummary();
                    
                    case 0 -> {
                        computers.save();
                        users.save();
                        System.out.println("Records saved. Goodbye!");
                        running = false;
                    }
                    
                    default -> System.out.println("Invalid option. Please try again.");
                }
                
                if (running) {
                    System.out.println("\nPress ENTER to return to the main menu...");
                    scanner.nextLine();
                }
            }
        }
    }

    private void printHeader() {

        System.out.println("\n==================================================");
        System.out.println("       SCHOOL COMPUTER LAB MANAGEMENT SYSTEM");
        System.out.println("==================================================");
        System.out.println("Track computers, users, assignments, and maintenance.");
    }

    private void printMenu() {

        System.out.println("\n-------------------- MAIN MENU --------------------");
        System.out.println("1. Register a computer");
        System.out.println("2. Register a student/instructor");
        System.out.println("3. View all computers");
        System.out.println("4. View all users");
        System.out.println("5. Assign a computer");
        System.out.println("6. Release a computer");
        System.out.println("7. Report a computer for maintenance");
        System.out.println("8. Complete maintenance");
        System.out.println("9. View laboratory summary");
        System.out.println("0. Save and exit");
        System.out.println("---------------------------------------------------");
    }

    // OPTION 1: REGISTER COMPUTER
    private void registerComputer() {

        System.out.println("===== REGISTER COMPUTER =====");

        String id = readText("Computer ID (e.g. PC-01): ");
        String description = readText("Computer description: ");

        if (service.registerComputer(id, description)) {
            System.out.println("SUCCESS: Computer " + id + " was registered.");
        } else {
            System.out.println("ERROR: Computer ID already exists or input is invalid.");
        }
    }

    // OPTION 2: REGISTER USER
    private void registerUser() {

        System.out.println("===== REGISTER USER =====");

        String id = readText("User ID: ");
        String name = readText("Full name: ");
        String role = readText("Role (STUDENT/INSTRUCTOR): ");

        if (service.registerUser(id, name, role)) {
            System.out.println("SUCCESS: User " + id + " was registered.");
        } else {
            System.out.println("ERROR: Duplicate ID, invalid role, or invalid input.");
        }
    }

    // OPTION 3: VIEW ALL COMPUTERS
    private void showComputers() {

        System.out.println("===== ALL REGISTERED COMPUTERS =====");

        List<Computer> list = service.getComputers();

        if (list.isEmpty()) {
            System.out.println("No computers registered yet.");
            return;
        }

        System.out.printf("%-12s %-25s %-16s %-15s%n",
                "ID", "DESCRIPTION", "STATUS", "ASSIGNED USER");

        System.out.println("--------------------------------------------------------------------------");

        for (Computer c : list) {

            String assignedUser = c.getAssignedUserId();

            if (assignedUser == null || assignedUser.isEmpty()) {
                assignedUser = "-";
            }

            System.out.printf("%-12s %-25s %-16s %-15s%n",
                    c.getId(),
                    c.getDescription(),
                    c.getStatus(),
                    assignedUser);
        }

        System.out.println("--------------------------------------------------------------------------");
        System.out.println("Total computers: " + list.size());
    }

    // OPTION 4: VIEW ALL USERS
    private void showUsers() {

        System.out.println("===== ALL REGISTERED USERS =====");

        List<LabUser> list = service.getUsers();

        if (list.isEmpty()) {
            System.out.println("No users registered yet.");
            return;
        }

        System.out.printf("%-14s %-25s %-15s%n",
                "USER ID", "NAME", "ROLE");

        System.out.println("------------------------------------------------------");

        for (LabUser user : list) {

            System.out.printf("%-14s %-25s %-15s%n",
                    user.getId(),
                    user.getName(),
                    user.getRole());
        }

        System.out.println("------------------------------------------------------");
        System.out.println("Total users: " + list.size());
    }

    // OPTION 5: ASSIGN COMPUTER
    private void assignComputer() {

        System.out.println("===== ASSIGN COMPUTER =====");

        String pc = readText("Computer ID: ");
        String user = readText("User ID: ");

        System.out.println(service.assignComputer(pc, user));
    }

    // OPTION 6: RELEASE COMPUTER
    private void releaseComputer() {

        System.out.println("===== RELEASE COMPUTER =====");

        String pc = readText("Computer ID to release: ");

        System.out.println(service.releaseComputer(pc));
    }

    // OPTION 7: REPORT MAINTENANCE
    private void reportMaintenance() {

        System.out.println("===== REPORT MAINTENANCE =====");

        String pc = readText("Computer ID: ");
        String note = readText("Issue/maintenance note: ");

        System.out.println(service.reportMaintenance(pc, note));
    }

    // OPTION 8: COMPLETE MAINTENANCE
    private void finishMaintenance() {

        System.out.println("===== COMPLETE MAINTENANCE =====");

        String pc = readText("Computer ID: ");

        System.out.println(service.completeMaintenance(pc));
    }

    // OPTION 9: LABORATORY SUMMARY
    private void showSummary() {

        System.out.println("===== LABORATORY SUMMARY =====");

        int available = 0;
        int inUse = 0;
        int maintenance = 0;

        List<Computer> computerList = service.getComputers();
        List<LabUser> userList = service.getUsers();

        for (Computer c : computerList) {

            if (null != c.getStatus()) switch (c.getStatus()) {
                case AVAILABLE -> available++;
                case IN_USE -> inUse++;
                case MAINTENANCE -> maintenance++;
                default -> {
                }
            }
        }

        System.out.println("Total computers  : " + computerList.size());
        System.out.println("Available        : " + available);
        System.out.println("In use           : " + inUse);
        System.out.println("Under maintenance: " + maintenance);
        System.out.println("Registered users : " + userList.size());
    }

    // INPUT VALIDATION FOR TEXT
    private String readText(String prompt) {

        while (true) {

            System.out.print(prompt);

            String value = scanner.nextLine().trim();

            if (!value.isEmpty() && !value.contains("|")) {
                return value;
            }

            System.out.println("Enter a valid value without the | character.");
        }
    }

    // INPUT VALIDATION FOR MENU NUMBERS
    private int readInt(String prompt) {

        while (true) {

            System.out.print(prompt);

            String value = scanner.nextLine().trim();

            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }
}

