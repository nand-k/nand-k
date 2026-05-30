
package LLD_Practice.TaskScheduler.model;

public class WorkerNode {

    private final String nodeId;
    private final int totalCpu;
    private final int totalMemory;
    private final int speed;

    private int availableCpu;
    private int availableMemory;

    private volatile WorkerStatus status = WorkerStatus.ACTIVE;

    public WorkerNode(String nodeId, int cpu, int memory, int speed) {
        this.nodeId = nodeId;
        this.totalCpu = cpu;
        this.totalMemory = memory;
        this.availableCpu = cpu;
        this.availableMemory = memory;
        this.speed = speed;
    }

    public synchronized boolean canRun(Task task) {
        return status == WorkerStatus.ACTIVE &&
                availableCpu >= task.getCpu() &&
                availableMemory >= task.getMemory();
    }

    public synchronized void allocate(Task task) {
        availableCpu -= task.getCpu();
        availableMemory -= task.getMemory();
    }

    public synchronized void release(Task task) {
        availableCpu += task.getCpu();
        availableMemory += task.getMemory();
    }

    public String getNodeId() { return nodeId; }
    public int getSpeed() { return speed; }

    public int getAvailableMemory() {
        return availableMemory;
    }

    public int getAvailableCpu() {
        return availableCpu;
    }

    public WorkerStatus getStatus() { return status; }
    public void setStatus(WorkerStatus status) { this.status = status; }
}
