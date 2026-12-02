public class Computer {
    private final String id;
    private final String description;
    private ComputerStatus status;
    private String assignedUserId;
    private String maintenanceNote;

    public Computer(String id, String description) {
        this(id, description, ComputerStatus.AVAILABLE, "", "");
    }
    public Computer(String id, String description, ComputerStatus status,
                    String assignedUserId, String maintenanceNote) {
        this.id = id;
        this.description = description;
        this.status = status;
        this.assignedUserId = assignedUserId;
        this.maintenanceNote = maintenanceNote;
    }
    public String getId() { return id; }
    public String getDescription() { return description; }
    public ComputerStatus getStatus() { return status; }
    public String getAssignedUserId() { return assignedUserId; }
    public String getMaintenanceNote() { return maintenanceNote; }

    public boolean assignTo(String userId) {
        if (status != ComputerStatus.AVAILABLE) return false;
        status = ComputerStatus.IN_USE;
        assignedUserId = userId;
        return true;
    }
    public boolean release() {
        if (status != ComputerStatus.IN_USE) return false;
        status = ComputerStatus.AVAILABLE;
        assignedUserId = "";
        return true;
    }
    public boolean reportMaintenance(String note) {
        if (status == ComputerStatus.IN_USE) return false;
        status = ComputerStatus.MAINTENANCE;
        assignedUserId = "";
        maintenanceNote = note;
        return true;
    }
    public boolean completeMaintenance() {
        if (status != ComputerStatus.MAINTENANCE) return false;
        status = ComputerStatus.AVAILABLE;
        maintenanceNote = "";
        return true;
    }
    public String toDataLine() {
        return id + "|" + description + "|" + status.name() + "|" +
               assignedUserId + "|" + maintenanceNote;
    }
}
