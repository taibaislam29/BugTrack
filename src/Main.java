import java.io.File;
import java.util.List;
import java.util.Collections;

public class Main {

    private static final FileBugRepository repository =
            new FileBugRepository(new File("bugs.txt"));

    public static void main(String[] args) {

        javax.swing.SwingUtilities.invokeLater(() -> {
            SwingTest.main(args);
        });
    }

    public static void loadBugs() {
        repository.loadBugs();
    }

    public static void addBug(String title,
                              String description,
                              String priority) {

        addBug(title, description, priority, "SOFTWARE");
    }

    public static void addBug(String title,
                              String description,
                              String priority,
                              String type) {

        int id = repository.getNextId();

        Priority bugPriority = Priority.valueOf(
                priority.trim().toUpperCase()
        );

        Bug bug;

        if (type.equalsIgnoreCase("UI")) {

            bug = new UIBug(
                    id, title, description,
                    bugPriority, Status.OPEN
            );

        } else {

            bug = new SoftwareBug(
                    id, title, description,
                    bugPriority, Status.OPEN
            );
        }

        repository.addBug(bug);
    }

    public static List<Bug> getBugs() {
        return repository.getBugs();
    }

    public static Bug searchBug(int bugID) {
        return repository.searchBug(bugID);
    }

    public static boolean updateBugStatus(
            int bugID, String newStatus) {

        try {
            Status status = Status.valueOf(
                    newStatus.trim().toUpperCase()
            );

            return repository.updateBugStatus(bugID, status);

        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    public static List<Bug> searchBugs(String keyword) {
        return repository.searchBugs(keyword);
    }

    public static List<Bug> filterByPriority(String priority) {

        try {
            return repository.filterByPriority(
                    Priority.valueOf(priority.toUpperCase())
            );
        } catch (IllegalArgumentException e) {
            return Collections.emptyList();
        }
    }

    public static List<Bug> filterByStatus(String status) {

        try {
            return repository.filterByStatus(
                    Status.valueOf(status.toUpperCase())
            );
        } catch (IllegalArgumentException e) {
            return Collections.emptyList();
        }
    }

    public static void saveBugs() {
        repository.saveBugs();
    }
}