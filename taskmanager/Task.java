package taskmanager;

public class Task implements Comparable<Task> {
    private final String title;
    private final String description;
    private final int priority;

    public Task(String title, String description, int priority) throws Exception {
        if (title == null || title.trim().isEmpty()) {
            throw new Exception("Task title cannot be empty.");
        }
        if (priority < 1 || priority > 5) {
            throw new Exception("Priority must be in range 1-5.");
        }
        this.title = title;
        this.description = description;
        this.priority = priority;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public int getPriority() {
        return priority;
    }

    @Override
    public String toString() {
        return String.format("%-20s | %-40s | Priority: %d", title, description, priority);
    }

    @Override
    public int compareTo(Task other) {
        return Integer.compare(this.priority, other.priority);
    }
}
