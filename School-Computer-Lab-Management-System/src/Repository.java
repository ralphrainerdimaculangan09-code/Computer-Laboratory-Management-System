import java.util.List;

public interface Repository<T> {
    List<T> findAll();
    void load();
    void save();
}
