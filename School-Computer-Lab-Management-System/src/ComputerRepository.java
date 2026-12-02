
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class ComputerRepository implements Repository<Computer> {

    private final List<Computer> computers = new ArrayList<>();
    private final Path file = Paths.get("data", "computers.txt");

    @Override
    public List<Computer> findAll() {
        return new ArrayList<>(computers);
    }

    public Computer findById(String id) {
        for (Computer c : computers) {
            if (c.getId().equalsIgnoreCase(id)) {
                return c;
            }
        }
        return null;
    }

    public boolean add(Computer computer) {
        if (findById(computer.getId()) != null) {
            return false;
        }

        computers.add(computer);
        save();
        return true;
    }

    @Override
    public void load() {
        computers.clear();

        try {
            if (!Files.exists(file)) return;

            for (String line : Files.readAllLines(file, StandardCharsets.UTF_8)) {
                String[] p = line.split("\\|", -1);

                if (p.length != 5) continue;

                try {
                    computers.add(new Computer(
                        p[0],
                        p[1],
                        ComputerStatus.valueOf(p[2]),
                        p[3],
                        p[4]
                    ));
                } catch (IllegalArgumentException ignored) {
                    System.out.println("Invalid computer record: " + line);
                }
            }

        } catch (IOException e) {
            System.out.println("Could not load computer records: " + e.getMessage());
        }
    }

    @Override
    public void save() {
        try {
            Files.createDirectories(file.getParent());

            List<String> lines = new ArrayList<>();

            for (Computer c : computers) {
                lines.add(c.toDataLine());
            }

            Files.write(file, lines, StandardCharsets.UTF_8);

        } catch (IOException e) {
            System.out.println("Could not save computer records: " + e.getMessage());
        }
    }
}

