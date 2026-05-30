package LLD_Practice.TaskScheduler.simulation;

import LLD_Practice.TaskScheduler.model.*;
import LLD_Practice.TaskScheduler.service.TaskSchedulerService;

import java.util.List;

public class SchedulerTest {

    public static void main(String[] args) throws InterruptedException {

        TaskSchedulerService scheduler = new TaskSchedulerService();

//        scheduler.registerWorker("W1", 4, 16, 5);
//        scheduler.registerWorker("W2", 8, 32, 10);
//
//        print("Workers", scheduler.listWorkers());
//        scheduler.resetScheduler();
//
//
//
//        scheduler.registerWorker("W1", 4, 16, 5);
//        scheduler.registerWorker("W2", 8, 32, 10);
//
//        scheduler.submitTasks(List.of(
//                new Task("T1", 2, 8, 5, TaskPriority.MEDIUM),
//                new Task("T2", 4, 16, 10, TaskPriority.LOW)
//        ));
//
//        Thread.sleep(1000);
//        print("Tasks", scheduler.listTasks());
//        scheduler.resetScheduler();
//
//
//        scheduler.registerWorker("W1", 4, 16, 5);
//
//        scheduler.submitTasks(List.of(
//                new Task("T1", 2, 8, 3, TaskPriority.HIGH)
//        ));
//
//        Thread.sleep(4000);
//        print("Tasks", scheduler.listTasks());
//        scheduler.resetScheduler();
//
//
//
//        scheduler.registerWorker("W1", 6, 32, 5);
//
//        scheduler.submitTasks(List.of(
//                new Task("T1", 2, 4, 6, TaskPriority.MEDIUM),
//                new Task("T2", 2, 4, 6, TaskPriority.MEDIUM)
//        ));
//
//        Thread.sleep(1000);
//        print("Tasks", scheduler.listTasks());
//        scheduler.resetScheduler();

        scheduler.registerWorker("W1", 6, 32, 5);
        scheduler.registerWorker("W2", 8, 32, 10);

        print("WorkerStatus",scheduler.listWorkers());
        scheduler.submitTasks(List.of(
                new Task("T1", 2, 8, 5, TaskPriority.HIGH),
                new Task("T2", 4, 16, 5, TaskPriority.MEDIUM),
                new Task("T3", 1, 2, 1, TaskPriority.MEDIUM)
        ));
        print("Tasks", scheduler.listTasks());
        Thread.sleep(2000);
//        print("Tasks", scheduler.listTasks());
        System.out.println("\nBefore Failure:");
        print("Tasks", scheduler.listTasks());

        scheduler.simulateWorkerFailure("W2");

//        Thread.sleep(5000);
        System.out.println("\nAfter Failure:");
        print("Tasks", scheduler.listTasks());
        print("Workers", scheduler.listWorkers());

        Thread.sleep(5000);
        print("Tasks", scheduler.listTasks());
//
//        Thread.sleep(3000);
//        scheduler.submitTasks(List.of(
//                new Task("T3", 2, 8, 10, TaskPriority.HIGH),
//                new Task("T4", 4, 16, 10, TaskPriority.MEDIUM)
//        ));
//
//        print("Tasks", scheduler.listTasks());
//        scheduler.resetScheduler();
//        scheduler.registerWorker("W1", 4, 16, 5);
//
//        scheduler.submitTasks(List.of(
//                new Task("T1", 2, 8, 10, TaskPriority.HIGH)
//        ));
//
//        Thread.sleep(500);
//        scheduler.cancelTask("T1");
//
//        print("Tasks", scheduler.listTasks());
//
//
//
//        scheduler.resetScheduler();
//        scheduler.registerWorker("W1", 2, 4, 3);
//
//        scheduler.submitTasks(List.of(
//                new Task("T1", 2, 4, 10, TaskPriority.HIGH),
//                new Task("T2", 2, 4, 10, TaskPriority.HIGH),
//                new Task("T3", 2, 4, 10, TaskPriority.HIGH)
//        ));
//
//        Thread.sleep(1000);
//        print("Workers", scheduler.listWorkers());
//        print("Tasks", scheduler.listTasks());
    }

    private static void print(String title, List<?> data) {
        System.out.println("\n" + title + ":");
        data.forEach(System.out::println);
    }
}
