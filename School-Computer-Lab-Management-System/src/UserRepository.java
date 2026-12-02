
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class UserRepository implements Repository<LabUser> {

    private final List<LabUser> users = new ArrayList<>();
    private final Path file = Paths.get("data", "users.txt");

    @Override
    public List<LabUser> findAll() {
        return new ArrayList<>(users);
    }

    public LabUser findById(String id) {
        for (LabUser u : users) {
            if (u.getId().equalsIgnoreCase(id)) {
                return u;
            }
        }
        return null;
    }

    public boolean add(LabUser user) {
        if (findById(user.getId()) != null) {
            return false;
        }

        users.add(user);
        save();
        return true;
    }

    @Override
    public void load() {
        users.clear();

        try {
            if (!Files.exists(file)) return;

            for (String line : Files.readAllLines(file, StandardCharsets.UTF_8)) {
                String[] p = line.split("\\|", -1);

                if (p.length != 3) continue;

                if ("STUDENT".equalsIgnoreCase(p[0])) {
                    users.add(new Student(p[1], p[2]));
                } else if ("INSTRUCTOR".equalsIgnoreCase(p[0])) {
                    users.add(new Instructor(p[1], p[2]));
                }
            }

        } catch (IOException e) {
            System.out.println("Could not load user records: " + e.getMessage());
        }
    }

    @Override
    public void save() {
        try {
            Files.createDirectories(file.getParent());

            List<String> lines = new ArrayList<>();

            for (LabUser u : users) {
                lines.add(u.toDataLine());
            }

            Files.write(file, lines, StandardCharsets.UTF_8);

        } catch (IOException e) {
            System.out.println("Could not save user records: " + e.getMessage());
        }
    }
}