
package LLD_Practice.TaskScheduler.service;

import LLD_Practice.TaskScheduler.model.*;

import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.locks.ReentrantLock;

public class TaskSchedulerService {

    private final Map<String, WorkerNode> workers = new ConcurrentHashMap<>();
    private final Map<String, Task> tasks = new ConcurrentHashMap<>();

    private final Queue<Task> taskQueue =
            new PriorityBlockingQueue<>(100,
                    Comparator.comparing(Task::getPriority));

    private final ScheduledExecutorService executor =
            Executors.newScheduledThreadPool(4);

    private final ReentrantLock lock = new ReentrantLock();

    private int autoWorkerCount = 0;
    private static final int MAX_AUTO_WORKERS = 5;

    /* ================= Worker APIs ================= */

    public void registerWorker(String nodeId, int cpu, int memory, int speed) {
        lock.lock();
        try {
            workers.put(nodeId, new WorkerNode(nodeId, cpu, memory, speed));
            scheduleQueuedTasks();
        } finally {
            lock.unlock();
        }
    }

    public void simulateWorkerFailure(String nodeId) {
        lock.lock();
        try {
            WorkerNode worker = workers.get(nodeId);
            if (worker == null) return;

            worker.setStatus(WorkerStatus.INACTIVE);

            for (Task task : tasks.values()) {
                if (nodeId.equals(task.getAssignedTo())
                        && task.getStatus() == TaskStatus.ASSIGNED) {
                    worker.release(task);
                    task.setAssignedTo(null);
                    task.setStatus(TaskStatus.QUEUED);
                    taskQueue.offer(task);
                }
            }
            scheduleQueuedTasks();
        } finally {
            lock.unlock();
        }
    }

    /* ================= Task APIs ================= */

    public void submitTasks(List<Task> newTasks) {
        lock.lock();
        try {
            for (Task task : newTasks) {
                tasks.put(task.getTaskId(), task);
                taskQueue.offer(task);
            }
            scheduleQueuedTasks();
        } finally {
            lock.unlock();
        }
    }

    public boolean cancelTask(String taskId) {
        lock.lock();
        try {
            Task task = tasks.get(taskId);
            if (task == null) return false;

            if (task.getStatus() == TaskStatus.QUEUED) {
                taskQueue.remove(task);
                task.setStatus(TaskStatus.CANCELLED);
                return true;
            }

            if (task.getStatus() == TaskStatus.ASSIGNED) {
                WorkerNode worker = workers.get(task.getAssignedTo());
                if (worker != null) worker.release(task);

                task.setAssignedTo(null);
                task.setStatus(TaskStatus.CANCELLED);
                scheduleQueuedTasks();
                return true;
            }
            return false;
        } finally {
            lock.unlock();
        }
    }

    /* ================= Core Scheduling ================= */

    private void scheduleQueuedTasks() {
        autoScaleIfNeeded();

        Iterator<Task> it = taskQueue.iterator();
        while (it.hasNext()) {
            Task task = it.next();
            WorkerNode worker = findBestWorker(task);

            if (worker == null) continue;

            it.remove();
            assignTask(task, worker);
        }
    }

    private WorkerNode findBestWorker(Task task) {
        return workers.values().stream()
                .filter(w -> w.canRun(task))
                .max(Comparator.comparingInt(WorkerNode::getSpeed))
                .orElse(null);
    }

    private void assignTask(Task task, WorkerNode worker) {
        worker.allocate(task);
        task.setAssignedTo(worker.getNodeId());
        task.setStatus(TaskStatus.ASSIGNED);
        task.setStartTime(System.currentTimeMillis());

        executor.schedule(() -> completeTask(task, worker),
                task.getExecutionTime(), TimeUnit.SECONDS);

        executor.schedule(() -> timeoutCheck(task, worker),
                (long) (task.getExecutionTime() * 1.2), TimeUnit.SECONDS);
    }

    private void completeTask(Task task, WorkerNode worker) {
        lock.lock();
        try {
            if (task.getStatus() == TaskStatus.ASSIGNED
                    && worker.getStatus() == WorkerStatus.ACTIVE) {
                worker.release(task);
                task.setStatus(TaskStatus.COMPLETED);
            }
            scheduleQueuedTasks();
        } finally {
            lock.unlock();
        }
    }

    private void timeoutCheck(Task task, WorkerNode worker) {
        lock.lock();
        try {
            if (task.getStatus() == TaskStatus.ASSIGNED) {
                worker.release(task);
                task.setAssignedTo(null);
                task.setStatus(TaskStatus.QUEUED);
                taskQueue.offer(task);
            }
        } finally {
            lock.unlock();
        }
    }

    public List<String> listWorkers() {
        return workers.values().stream()
                .map(w -> String.format(
                        "Worker[id=%s, status=%s,availMemo=%s, availMemo=%s,]",
                        w.getNodeId(), w.getStatus(),w.getAvailableMemory(),w.getAvailableCpu()))
                .toList();
    }

    public List<String> listTasks() {
        return tasks.values().stream()
                .map(t -> String.format(
                        "Task[id=%s, status=%s, assignedTo=%s, priority=%s]",
                        t.getTaskId(),
                        t.getStatus(),
                        t.getAssignedTo(),
                        t.getPriority()))
                .toList();
    }

    public void resetScheduler() {
        lock.lock();
        try {
            workers.clear();
            tasks.clear();
            taskQueue.clear();
        } finally {
            lock.unlock();
        }
    }


    /* ================= Auto Scaling ================= */

    private void autoScaleIfNeeded() {
        if (taskQueue.size() > workers.size() * 2
                && autoWorkerCount < MAX_AUTO_WORKERS) {

            autoWorkerCount++;
            registerWorker("auto-worker-" + autoWorkerCount,
                    8, 16, 5);
        }
    }
}
