package com.yourname.scheduler;

import com.yourname.scheduler.factory.TaskFactory; // Import the factory
import com.yourname.scheduler.model.Priority;
import com.yourname.scheduler.model.Task;
import com.yourname.scheduler.observer.ConsoleNotifier; // Import the observer
import com.yourname.scheduler.observer.ScheduleObserver; // Import the observer interface
import com.yourname.scheduler.service.ScheduleManager;

import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        ScheduleManager scheduleManager = ScheduleManager.getInstance();
        Scanner scanner = new Scanner(System.in);
        
        // --- OBSERVER PATTERN SETUP ---
        // 1. Create a concrete observer instance.
        ScheduleObserver consoleNotifier = new ConsoleNotifier();
        // 2. Register the observer with the subject (ScheduleManager).
        scheduleManager.addObserver(consoleNotifier);
        
        System.out.println("--- Astronaut Daily Schedule Organizer ---");

        while (true) {
            printMenu();
            System.out.print("> ");
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                continue;
            }

            String[] parts = input.split(",", 2);
            String command = parts[0].trim().toLowerCase();

            try {
                switch (command) {
                    case "add":
                        if (parts.length < 2) {
                            System.err.println("Invalid format. Use: add,description,HH:mm,HH:mm,priority");
                            continue;
                        }
                        handleAddTask(parts[1], scheduleManager);
                        break;
                    case "remove":
                        if (parts.length < 2) {
                            System.err.println("Invalid format. Use: remove,description");
                            continue;
                        }
                        scheduleManager.removeTask(parts[1]);
                        break;
                    case "view":
                        handleViewTasks(scheduleManager);
                        break;
                    case "exit":
                        System.out.println("Exiting application. Goodbye!");
                        scanner.close();
                        return;
                    default:
                        System.err.println("Unknown command. Please try again.");
                        break;
                }
            } catch (Exception e) {
                System.err.println("An unexpected error occurred: " + e.getMessage());
            }
        }
    }

    private static void printMenu() {
        System.out.println("\nAvailable Commands:");
        System.out.println("  add,description,HH:mm,HH:mm,priority  (e.g., add,Morning Exercise,07:00,08:00,HIGH)");
        System.out.println("  remove,description                  (e.g., remove,Morning Exercise)");
        System.out.println("  view");
        System.out.println("  exit");
    }

    private static void handleAddTask(String arguments, ScheduleManager scheduleManager) {
        String[] taskParts = arguments.split(",", 4);
        if (taskParts.length < 4) {
            System.err.println("Invalid add format. Please provide all four arguments.");
            return;
        }

        try {
            String description = taskParts[0].trim();
            LocalTime startTime = LocalTime.parse(taskParts[1].trim());
            LocalTime endTime = LocalTime.parse(taskParts[2].trim());
            Priority priority = Priority.valueOf(taskParts[3].trim().toUpperCase());

            // --- FACTORY PATTERN USAGE ---
            // Use the factory to create the task. The factory now contains the validation logic.
            Task newTask = TaskFactory.createTask(description, startTime, endTime, priority);
            scheduleManager.addTask(newTask);

        } catch (DateTimeParseException e) {
            System.err.println("Error: Invalid time format. Please use HH:mm.");
        } catch (IllegalArgumentException e) {
            // This can now be thrown by both Priority.valueOf() and our TaskFactory.
            System.err.println(e.getMessage());
        }
    }

    private static void handleViewTasks(ScheduleManager scheduleManager) {
        List<Task> tasks = scheduleManager.getTasks();
        if (tasks.isEmpty()) {
            System.out.println("No tasks scheduled for the day.");
        } else {
            System.out.println("\n--- Scheduled Tasks (Sorted by Start Time) ---");
            for (Task task : tasks) {
                System.out.println(task);
            }
            System.out.println("--------------------------------------------");
        }
    }
}