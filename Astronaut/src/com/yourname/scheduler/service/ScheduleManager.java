package com.yourname.scheduler.service;

import com.yourname.scheduler.model.Task;
import com.yourname.scheduler.observer.ScheduleObserver;

import java.util.ArrayList;
import java.util.List;

public class ScheduleManager {

    private static final ScheduleManager instance = new ScheduleManager();
    private final List<Task> tasks;
    private final List<ScheduleObserver> observers;

    private ScheduleManager() {
        this.tasks = new ArrayList<>();
        this.observers = new ArrayList<>(); 
    }

    public static ScheduleManager getInstance() {
        return instance;
    }
    
    public void addObserver(ScheduleObserver observer) {
        this.observers.add(observer);
    }
    
    private void notifyObservers(String message) {
        for (ScheduleObserver observer : this.observers) {
            observer.update(message);
        }
    }

    public boolean addTask(Task newTask) {
        if (hasConflict(newTask)) {
            notifyObservers("Error: Task '" + newTask.getDescription() + "' conflicts with an existing task.");
            return false;
        }
        this.tasks.add(newTask);
        notifyObservers("Task '" + newTask.getDescription() + "' added successfully.");
        return true;
    }

    private boolean hasConflict(Task newTask) {
        for (Task existingTask : this.tasks) {
            if (newTask.getStartTime().isBefore(existingTask.getEndTime()) &&
                newTask.getEndTime().isAfter(existingTask.getStartTime())) {
                return true;
            }
        }
        return false;
    }

    public boolean removeTask(String description) {
        boolean removed = this.tasks.removeIf(task ->
            task.getDescription().equalsIgnoreCase(description.trim())
        );
        if (removed) {
            notifyObservers("Task '" + description + "' removed successfully.");
        } else {
            notifyObservers("Error: Task '" + description + "' not found.");
        }
        return removed;
    }

    public List<Task> getTasks() {
        List<Task> sortedTasks = new ArrayList<>(this.tasks);
        sortedTasks.sort(java.util.Comparator.comparing(Task::getStartTime));
        return sortedTasks;
    }
}