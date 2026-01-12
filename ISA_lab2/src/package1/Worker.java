package package1;

public class Worker extends Thread {
    private final String name;
    private final TaskQueue queue;
    private final TaskArchive archive;

    public Worker(String name, TaskQueue queue,  TaskArchive archive) {
        this.name = name;
        this.queue = queue;
        this.archive = archive;
    }

    @Override
    public void run() {
        try {
            while (!isInterrupted()) {
                int task = queue.retrieveTask();
                //System.out.println(task);

                Thread.sleep(2000);
                Calculation calc = new Calculation(task);
                int resultInt = calc.getResult();

                String result = this.name +
                        ": " + task + ", Answer: " + resultInt;

                archive.archiveTask(result);
                System.out.println(result + " is archived.");
            }
        }
        catch (InterruptedException e) {
            System.out.println(this.name + " interrupted.");
        }
    }
}
