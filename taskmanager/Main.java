package taskmanager;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TaskManager manager = new TaskManager();
        long start = System.currentTimeMillis();

        boolean running = true;

        while (running) {
            System.out.println("\n--- TASK MANAGER MENU ---");
            System.out.println("1. Load tasks from file");
            System.out.println("2. Add a new task");
            System.out.println("3. Display all tasks");
            System.out.println("4. Search tasks by title");
            System.out.println("5. Save tasks to file");
            System.out.println("6. Show statistics");
            System.out.println("0. Exit");
            System.out.print("Select an option: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        System.out.print("Enter file name: ");
                        String inputFile = scanner.nextLine();
                        try {
                            manager.loadFromFile(inputFile);
                            System.out.println("Tasks loaded successfully.");
                        } catch (IOException e) {
                            System.out.println("Load error: " + e.getMessage());
                        }
                        break;

                    case 2:
                        try {
                            System.out.print("Title: ");
                            String title = scanner.nextLine();
                            System.out.print("Description: ");
                            String description = scanner.nextLine();
                            System.out.print("Priority (1-5): ");
                            int priority = Integer.parseInt(scanner.nextLine());

                            Task task = new Task(title, description, priority);
                            manager.addTask(task);
                            System.out.println("Task added successfully.");
                        } catch (Exception e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                        break;

                    case 3:
                        manager.sortTasks();
                        List<Task> tasks = manager.getTasks();
                        if (tasks.isEmpty()) {
                            System.out.println("No tasks available.");
                        } else {
                            for (Task task : tasks) {
                                System.out.println(task);
                            }
                        }
                        break;

                    case 4:
                        System.out.print("Enter title keyword: ");
                        String keyword = scanner.nextLine();
                        List<Task> results = manager.searchByTitle(keyword);
                        if (results.isEmpty()) {
                            System.out.println("No matching tasks found.");
                        } else {
                            for (Task task : results) {
                                System.out.println(task);
                            }
                        }
                        break;

                    case 5:
                        System.out.print("Enter file name: ");
                        String outputFile = scanner.nextLine();
                        try {
                            manager.saveToFile(outputFile);
                            System.out.println("Tasks saved successfully.");
                        } catch (IOException e) {
                            System.out.println("Save error: " + e.getMessage());
                        }
                        break;

                    case 6:
                        manager.showStats();
                        break;

                    case 0:
                        running = false;
                        break;

                    default:
                        System.out.println("Unknown option.");
                        break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }

        long end = System.currentTimeMillis();
        System.out.printf("Program runtime: %.2f seconds%n", (end - start) / 1000.0);
        scanner.close();
    }
}
