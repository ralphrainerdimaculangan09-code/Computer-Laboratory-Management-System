public class Student extends LabUser {
    public Student(String id, String name) { super(id, name); }
    @Override public String getRole() { return "STUDENT"; }
}
