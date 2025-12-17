package datamodel;
import java.util.Optional;

public interface NameSplitter {
    static NameSplitter getInstance() {
        return NameSplitterImpl.getInstance();
    }
    public record SplitName(String name, String firstNames) { }
    Optional<SplitName> split(String name);
}