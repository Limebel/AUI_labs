package packageMain;

import package1.*;

import java.util.LinkedList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int threadsNumber = 0;
        try {
            threadsNumber = Integer.parseInt(args[0]);
        } catch (NumberFormatException e) {
            System.err.println("Input number of threads not understandable.");
            System.exit(1);
        }

        TaskQueue queue = new TaskQueue();
        TaskArchive results = new TaskArchive();

        LinkedList<Worker> workers = new LinkedList<>();
        for (int i = 0; i < threadsNumber; i++) {
            Worker worker = new Worker("Worker-"+ i,
                    queue, results);
            worker.start();
            workers.add(worker);
        }

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter tasks for calculation: ");

        while (true) {
            String input = scanner.nextLine();
            if (input.equals("exit")) {
                System.out.println("Exiting...");
                for (Worker worker : workers) {
                    worker.interrupt();
                }
                for (Worker worker : workers) {
                    try {
                        worker.join();
                    } catch (InterruptedException e) {}
                }
                System.exit(0);
            }
            if (input.equals("archive")) {
                for (String result : results.getArchivedTasks()) {
                    System.out.println(result);
                }
                continue;
            }

            try {
                int task = Integer.parseInt(input);
                queue.submitTask(task);
            } catch (NumberFormatException e) {
                System.err.println("Invalid input task.");
            }
        }
    }
}