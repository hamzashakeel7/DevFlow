public abstract class Task {
    // 'protected' means variables are hidden from the outside,
    // but child classes (like DesignTask) can still use them.
    protected String taskName;

    public Task(String taskName) {
        this.taskName = taskName;
    }

    public String getTaskName() {
        return taskName;
    }

    // Abstraction in action: We define the method here,
    // but leave it blank so the child classes are forced to write the actual logic.
    public abstract double calculateCost();
}