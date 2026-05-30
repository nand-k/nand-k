package LLD_Practice.TaskScheduler.model;

public class Task {

    private final String taskId;
    private final int cpu;
    private final int memory;
    private final int executionTime;
    private final TaskPriority priority;

    private volatile TaskStatus status = TaskStatus.QUEUED;
    private volatile String assignedTo;
    private volatile long startTime;

    public Task(String taskId, int cpu, int memory, int executionTime, TaskPriority priority) {
        this.taskId = taskId;
        this.cpu = cpu;
        this.memory = memory;
        this.executionTime = executionTime;
        this.priority = priority;
    }

    public String getTaskId() { return taskId; }
    public int getCpu() { return cpu; }
    public int getMemory() { return memory; }
    public int getExecutionTime() { return executionTime; }
    public TaskPriority getPriority() { return priority; }

    public TaskStatus getStatus() { return status; }
    public void setStatus(TaskStatus status) { this.status = status; }

    public String getAssignedTo() { return assignedTo; }
    public void setAssignedTo(String assignedTo) { this.assignedTo = assignedTo; }

    public long getStartTime() { return startTime; }
    public void setStartTime(long startTime) { this.startTime = startTime; }
}

