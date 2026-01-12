package package1;

import java.util.LinkedList;

public class TaskQueue {
    private final LinkedList<Integer> tasks = new LinkedList<>();

    public synchronized void submitTask(int task) {
        tasks.add(task);
        notify();
    }

    public synchronized int retrieveTask() throws InterruptedException {
        while (tasks.isEmpty()) {
            wait();
        }
        return tasks.removeFirst();
    }
}
