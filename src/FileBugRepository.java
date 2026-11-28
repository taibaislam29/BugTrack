import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.HashSet;
import java.util.Set;
import java.util.Objects;

public class FileBugRepository implements BugRepository {

    // Encapsulation
    private final List<Bug> bugs = new ArrayList<>();
    private final Path filePath;

    // Constructor
    public FileBugRepository() {
        this(Files.isDirectory(Paths.get("src"))
                ? Paths.get("src/bugs.txt")
                : Paths.get("bugs.txt"));
    }

    public FileBugRepository(Path filePath) {
        this.filePath = filePath;
    }

    // Load existing bugs
    @Override
    public void loadBugs() throws IOException {

        if (!Files.exists(filePath)) {
            bugs.clear();
            return;
        }

        List<String> lines = Files.readAllLines(filePath);
        List<Bug> loaded = new ArrayList<>();
        Set<Integer> usedIds = new HashSet<>();

        int nextId = 1;

        // Find existing permanent IDs first
        for (String line : lines) {

            if (line.startsWith("ID: ")) {
                try {
                    int id = Integer.parseInt(
                            line.split("\\|", -1)[0]
                                    .substring(4).trim());

                    if (id <= 0 || !usedIds.add(id)) {
                        throw new IllegalArgumentException(
                                "Invalid or duplicate ID");
                    }

                    nextId = Math.max(nextId, id + 1);

                } catch (IllegalArgumentException ex) {
                    throw new IOException(
                            "Invalid saved bug ID", ex);
                }
            }
        }

        for (String line : lines) {

            if (line.isBlank()) {
                continue;
            }

            String[] parts = line.split("\\s*\\|\\s*", -1);

            try {
                int id;
                String type;
                int offset;

                // New file format
                if (parts.length == 6) {
                    id = Integer.parseInt(
                            readField(parts[0], "ID"));

                    type = readField(parts[1], "Type");
                    offset = 2;
                }

                // Old file format
                else if (parts.length == 4) {
                    id = nextId++;
                    type = "SOFTWARE";
                    offset = 0;
                }

                else {
                    throw new IllegalArgumentException(
                            "Invalid bug format");
                }

                String title = readField(parts[offset], "Title");

                String description = readField(parts[offset + 1],
                        "Description");

                Priority priority = Priority.valueOf(
                        readField(parts[offset + 2],
                                "Priority"));

                Status status = Status.valueOf(
                        readField(parts[offset + 3],
                                "Status"));

                Bug bug;

                // Polymorphism
                if (type.equals("UI")) {
                    bug = new UIBug(
                            id, title, description,
                            priority, status);

                } else if (type.equals("SOFTWARE")) {
                    bug = new SoftwareBug(
                            id, title, description,
                            priority, status);

                } else {
                    throw new IllegalArgumentException(
                            "Unknown bug type");
                }

                loaded.add(bug);

            } catch (IllegalArgumentException ex) {
                throw new IOException(
                        "Invalid bug record: " + line, ex);
            }
        }

        bugs.clear();
        bugs.addAll(loaded);
    }

    private String readField(String part, String name) {

        String prefix = name + ":";

        if (!part.startsWith(prefix)) {
            throw new IllegalArgumentException(
                    "Missing field: " + name);
        }

        return part.substring(prefix.length()).trim();
    }

    // Save all bugs permanently
    @Override
    public void saveBugs() throws IOException {

        List<String> lines = new ArrayList<>();

        for (Bug bug : bugs) {
            lines.add(bug.getBugDetails());
        }

        Path target = filePath.toAbsolutePath();

        Path temporary = Files.createTempFile(
                target.getParent(), "bugs-", ".tmp");

        try {
            Files.write(temporary, lines);

            Files.move(temporary, target,
                    StandardCopyOption.REPLACE_EXISTING);

        } finally {
            Files.deleteIfExists(temporary);
        }
    }

    // Generate unique bug ID
    @Override
    public int generateNextId() {

        int maxId = 0;

        for (Bug bug : bugs) {
            maxId = Math.max(maxId, bug.getId());
        }

        return maxId + 1;
    }

    // Report a new bug
    @Override
    public void addBug(Bug bug) throws IOException {

        Objects.requireNonNull(bug, "Bug cannot be null");

        if (searchBug(bug.getId()) != null) {
            throw new IllegalArgumentException(
                    "Bug ID already exists");
        }

        Bug stored = copyBug(bug);

        stored.setTitle(sanitize(stored.getTitle()));
        stored.setDescription(
                sanitize(stored.getDescription()));

        bugs.add(stored);

        try {
            saveBugs();
        } catch (IOException ex) {
            bugs.remove(stored);
            throw ex;
        }
    }

    private String sanitize(String text) {
        return text.replaceAll("[\\r\\n|]", " ").trim();
    }

    // Return independent copies of bug objects
    private Bug copyBug(Bug bug) {

        if (bug.getBugType().equals("UI")) {
            return new UIBug(
                    bug.getId(),
                    bug.getTitle(),
                    bug.getDescription(),
                    bug.getPriority(),
                    bug.getStatus());
        }

        if (bug.getBugType().equals("SOFTWARE")) {
            return new SoftwareBug(
                    bug.getId(),
                    bug.getTitle(),
                    bug.getDescription(),
                    bug.getPriority(),
                    bug.getStatus());
        }

        throw new IllegalArgumentException(
                "Unsupported bug type");
    }

    // Retrieve all bugs
    @Override
    public List<Bug> getBugs() {

        List<Bug> result = new ArrayList<>();

        for (Bug bug : bugs) {
            result.add(copyBug(bug));
        }

        return result;
    }

    // Search using permanent ID
    @Override
    public Bug searchBug(int id) {

        for (Bug bug : bugs) {
            if (bug.getId() == id) {
                return copyBug(bug);
            }
        }

        return null;
    }

    // Search using keyword
    @Override
    public List<Bug> searchByKeyword(String keyword) {

        List<Bug> result = new ArrayList<>();

        if (keyword == null || keyword.isBlank()) {
            return result;
        }

        String search = keyword.trim()
                .toLowerCase(Locale.ROOT);

        for (Bug bug : bugs) {

            if (bug.getBugDetails()
                    .toLowerCase(Locale.ROOT)
                    .contains(search)) {

                result.add(copyBug(bug));
            }
        }

        return result;
    }

    // Update bug status
    @Override
    public boolean updateBugStatus(int id, Status status)
            throws IOException {

        Objects.requireNonNull(status, "Invalid status");

        for (Bug bug : bugs) {

            if (bug.getId() == id) {

                Status oldStatus = bug.getStatus();

                bug.setStatus(status);

                try {
                    saveBugs();
                } catch (IOException ex) {
                    bug.setStatus(oldStatus);
                    throw ex;
                }

                return true;
            }
        }

        return false;
    }

    // Filter by priority
    @Override
    public List<Bug> filterByPriority(Priority priority) {

        List<Bug> result = new ArrayList<>();

        for (Bug bug : bugs) {

            if (bug.getPriority() == priority) {
                result.add(copyBug(bug));
            }
        }

        return result;
    }

    // Filter by status
    @Override
    public List<Bug> filterByStatus(Status status) {

        List<Bug> result = new ArrayList<>();

        for (Bug bug : bugs) {

            if (bug.getStatus() == status) {
                result.add(copyBug(bug));
            }
        }

        return result;
    }
}
