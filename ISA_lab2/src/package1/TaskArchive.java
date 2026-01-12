package package1;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;


public class TaskArchive{
    private final List<String> tasks = Collections.synchronizedList(new LinkedList<>());

    public synchronized void archiveTask(String result) {
        tasks.add(result);
    }

    public synchronized LinkedList<String> getArchivedTasks() {
        return new LinkedList<>(tasks);
    }
}
