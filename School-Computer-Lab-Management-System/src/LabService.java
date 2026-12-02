import java.util.List;

public class LabService {
    private final ComputerRepository computers;
    private final UserRepository users;

    public LabService(ComputerRepository computers, UserRepository users) {
        this.computers = computers;
        this.users = users;
    }
    public List<Computer> getComputers() { return computers.findAll(); }
    public List<LabUser> getUsers() { return users.findAll(); }

    public boolean registerComputer(String id, String description) {
        return computers.add(new Computer(id, description));
    }
    public boolean registerUser(String id, String name, String role) {
        LabUser user;
        if ("STUDENT".equalsIgnoreCase(role)) user = new Student(id, name);
        else if ("INSTRUCTOR".equalsIgnoreCase(role)) user = new Instructor(id, name);
        else return false;
        return users.add(user);
    }
    public String assignComputer(String computerId, String userId) {
        Computer c = computers.findById(computerId);
        if (c == null) return "ERROR: Computer ID not found.";
        if (users.findById(userId) == null) return "ERROR: User ID not found.";
        if (!c.assignTo(userId)) return "ERROR: Computer is not available.";
        computers.save();
        return "SUCCESS: Computer assigned to user " + userId + ".";
    }
    public String releaseComputer(String computerId) {
        Computer c = computers.findById(computerId);
        if (c == null) return "ERROR: Computer ID not found.";
        if (!c.release()) return "ERROR: Computer is not currently in use.";
        computers.save();
        return "SUCCESS: Computer released and now available.";
    }
    public String reportMaintenance(String computerId, String note) {
        Computer c = computers.findById(computerId);
        if (c == null) return "ERROR: Computer ID not found.";
        if (!c.reportMaintenance(note)) return "ERROR: Release the computer before maintenance.";
        computers.save();
        return "SUCCESS: Computer marked for maintenance.";
    }
    public String completeMaintenance(String computerId) {
        Computer c = computers.findById(computerId);
        if (c == null) return "ERROR: Computer ID not found.";
        if (!c.completeMaintenance()) return "ERROR: Computer is not under maintenance.";
        computers.save();
        return "SUCCESS: Maintenance completed; computer is available.";
    }
}
