package datamodel;
import java.util.Optional;

public class NameSplitterImpl implements NameSplitter {
    private static final NameSplitterImpl instance = new NameSplitterImpl();
    private NameSplitterImpl() {}
    public static NameSplitterImpl getInstance() { return instance; }

    @Override
    public Optional<NameSplitter.SplitName> split(String name) {
        if (name == null || name.isBlank()) return Optional.empty();
        String cleanName = trim(name);
        if (cleanName.isEmpty()) return Optional.empty();

        String lastName = "";
        String firstNames = "";
        if (cleanName.matches(".*[,;].*")) {
            String[] parts = cleanName.split("[,;]", 2);
            lastName = trim(parts[0]);
            if (parts.length > 1) firstNames = trim(parts[1]);
        } else {
            int lastSpaceIndex = cleanName.lastIndexOf(' ');
            if (lastSpaceIndex != -1) {
                firstNames = trim(cleanName.substring(0, lastSpaceIndex));
                lastName = trim(cleanName.substring(lastSpaceIndex + 1));
            } else {
                lastName = cleanName;
            }
        }
        return Optional.of(new NameSplitter.SplitName(lastName, firstNames));
    }

    private String trim(String s) {
        if (s == null) return "";
        s = s.replaceAll("^[\\s\"',;]+", "");
        s = s.replaceAll("[\\s\"',;]+$", "");
        s = s.replaceAll("\\s+", " ");
        return s;
    }
}