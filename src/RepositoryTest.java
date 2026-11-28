import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class RepositoryTest {

    public static void main(String[] args) throws Exception {

        Path testFile = Files.createTempFile(
                "bugtrack-migration-", ".txt");

        try {

            // Create independent sample data
            Files.write(testFile, List.of(
                    "Title: Login Error | Description: Login button not working | Priority: HIGH | Status: FIXED",
                    "Title: Dashboard Error | Description: Dashboard not loading | Priority: MEDIUM | Status: OPEN"));

            BugRepository repository = new FileBugRepository(testFile);

            repository.loadBugs();

            System.out.println("Migrated Bugs:");

            for (Bug bug : repository.getBugs()) {
                System.out.println(bug.getBugDetails());
            }

            System.out.println("\nTotal bugs: "
                    + repository.getBugs().size());

            System.out.println("Next Bug ID: "
                    + repository.generateNextId());

            repository.saveBugs();
            repository.loadBugs();

            System.out.println("\nAfter Saving and Reloading:");

            for (Bug bug : repository.getBugs()) {
                System.out.println(bug.getBugDetails());
            }

            // Test encapsulation
            Bug copy = repository.searchBug(1);
            copy.setStatus(Status.OPEN);

            System.out.println("\nOriginal Bug 1 Status: "
                    + repository.searchBug(1).getStatus());

        } finally {
            Files.deleteIfExists(testFile);
        }
    }
}