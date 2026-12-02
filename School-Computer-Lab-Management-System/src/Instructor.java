public class Instructor extends LabUser {
    public Instructor(String id, String name) { super(id, name); }
    @Override public String getRole() { return "INSTRUCTOR"; }
}
