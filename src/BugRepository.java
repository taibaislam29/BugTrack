import java.util.List;
import java.io.IOException;

public interface BugRepository {

    void loadBugs() throws IOException;

    void saveBugs() throws IOException;

    int generateNextId();

    void addBug(Bug bug) throws IOException;

    List<Bug> getBugs();

    Bug searchBug(int id);

    List<Bug> searchByKeyword(String keyword);

    boolean updateBugStatus(int id, Status status)
            throws IOException;

    List<Bug> filterByPriority(Priority priority);

    List<Bug> filterByStatus(Status status);
}
