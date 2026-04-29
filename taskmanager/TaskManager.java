package taskmanager;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TaskManager {
    private final List<Task> tasks = new ArrayList<>();
    private int addCounter = 0;
    private int searchCounter = 0;

    public void loadFromFile(String filename) throws IOException {
        tasks.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line = reader.readLine();
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length != 3) {
                    System.out.println("Invalid CSV row skipped: " + line);
                    continue;
                }

                try {
                    tasks.add(new Task(parts[0], parts[1], Integer.parseInt(parts[2])));
                } catch (Exception e) {
                    System.out.println("Failed to load task: " + e.getMessage());
                }
            }
        }
    }

    public void saveToFile(String filename) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            writer.println("Title,Description,Priority");
            for (Task task : tasks) {
                writer.printf("%s,%s,%d%n", task.getTitle(), task.getDescription(), task.getPriority());
            }
        }
    }

    public void addTask(Task task) {
        tasks.add(task);
        addCounter++;
    }

    public List<Task> getTasks() {
        return tasks;
    }

    public void sortTasks() {
        Collections.sort(tasks);
    }

    public List<Task> searchByTitle(String keyword) {
        searchCounter++;
        List<Task> result = new ArrayList<>();
        for (Task task : tasks) {
            if (task.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(task);
            }
        }
        return result;
    }

    public void showStats() {
        System.out.println("Tasks added: " + addCounter);
        System.out.println("Search operations: " + searchCounter);
    }
}
