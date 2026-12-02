
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

public class LabManager {

    private final List<Computer> computers = new ArrayList<>();
    private final List<LabUser> users = new ArrayList<>();

    private final Path folder = Paths.get("data");
    private final Path computerFile = folder.resolve("computers.txt");
    private final Path userFile = folder.resolve("users.txt");

    public LabManager() {
        loadData();
    }

    public List<Computer> getComputers() {
        return new ArrayList<>(computers);
    }

    public List<LabUser> getUsers() {
        return new ArrayList<>(users);
    }

    // ADD COMPUTER
    public boolean addComputer(String id, String description) {
        if (findComputer(id) != null) {
            return false;
        }

        computers.add(new Computer(id, description));
        saveData();
        return true;
    }

    // ADD USER
    public boolean addUser(String id, String name, String role) {
        if (findUser(id) != null) {
            return false;
        }

        LabUser user;

        if ("student".equalsIgnoreCase(role)) {
            user = new Student(id, name);
        } else if ("instructor".equalsIgnoreCase(role)) {
            user = new Instructor(id, name);
        } else {
            return false;
        }

        users.add(user);
        saveData();
        return true;
    }

    // ASSIGN COMPUTER
    public boolean assignComputer(String computerId, String userId) {
        Computer c = findComputer(computerId);

        if (c == null || findUser(userId) == null) {
            return false;
        }

        boolean ok = c.assignTo(userId);

        if (ok) {
            saveData();
        }

        return ok;
    }

    // RELEASE COMPUTER
    public boolean releaseComputer(String id) {
        Computer c = findComputer(id);

        if (c == null) {
            return false;
        }

        boolean ok = c.release();

        if (ok) {
            saveData();
        }

        return ok;
    }

    // SEND COMPUTER TO MAINTENANCE
    public boolean sendToMaintenance(String id) {
        return sendToMaintenance(id, "Maintenance required");
    }

    // SEND COMPUTER TO MAINTENANCE WITH NOTE
    public boolean sendToMaintenance(String id, String note) {
        Computer c = findComputer(id);

        if (c == null) {
            return false;
        }

        boolean ok = c.reportMaintenance(note);

        if (ok) {
            saveData();
        }

        return ok;
    }

    // COMPLETE MAINTENANCE
    public boolean completeMaintenance(String id) {
        Computer c = findComputer(id);

        if (c == null ||
            c.getStatus() != ComputerStatus.MAINTENANCE) {
            return false;
        }

        boolean ok = c.completeMaintenance();

        if (ok) {
            saveData();
        }

        return ok;
    }

    // FIND USER
    public LabUser findUser(String id) {
        for (LabUser u : users) {
            if (u.getId().equalsIgnoreCase(id)) {
                return u;
            }
        }

        return null;
    }

    // FIND COMPUTER
    public Computer findComputer(String id) {
        for (Computer c : computers) {
            if (c.getId().equalsIgnoreCase(id)) {
                return c;
            }
        }

        return null;
    }

    // LOAD SAVED DATA
    private void loadData() {
        try {
            Files.createDirectories(folder);

            // LOAD USERS
            if (Files.exists(userFile)) {
                for (String line : Files.readAllLines(
                        userFile, StandardCharsets.UTF_8)) {

                    String[] p = line.split("\\|", -1);

                    if (p.length == 3 && p[0].equals("Student")) {
                        users.add(new Student(p[1], p[2]));

                    } else if (p.length == 3 &&
                               p[0].equals("Instructor")) {
                        users.add(new Instructor(p[1], p[2]));
                    }
                }
            }

            // LOAD COMPUTERS
            if (Files.exists(computerFile)) {
                for (String line : Files.readAllLines(
                        computerFile, StandardCharsets.UTF_8)) {

                    String[] p = line.split("\\|", -1);

                    if (p.length == 5 || p.length == 4) {
                        try {
                            ComputerStatus status =
                                ComputerStatus.valueOf(p[2]);

                            String maintenanceNote =
                                p.length == 5 ? p[4] : "";

                            computers.add(new Computer(
                                p[0],
                                p[1],
                                status,
                                p[3],
                                maintenanceNote
                            ));

                        } catch (IllegalArgumentException ignored) {
                            System.out.println(
                                "Warning: Invalid computer record: " + line
                            );
                        }
                    }
                }
            }

        } catch (IOException e) {
            System.out.println(
                "Warning: Could not load saved data: " + e.getMessage()
            );
        }
    }

    // SAVE DATA
    public void saveData() {
        try {
            Files.createDirectories(folder);

            // SAVE USERS
            List<String> ul = new ArrayList<>();

            for (LabUser u : users) {
                ul.add(u.toDataLine());
            }

            Files.write(
                userFile,
                ul,
                StandardCharsets.UTF_8
            );

            // SAVE COMPUTERS
            List<String> cl = new ArrayList<>();

            for (Computer c : computers) {
                cl.add(c.toDataLine());
            }

            Files.write(
                computerFile,
                cl,
                StandardCharsets.UTF_8
            );

        } catch (IOException e) {
            System.out.println(
                "Warning: Could not save data: " + e.getMessage()
            );
        }
    }
}
