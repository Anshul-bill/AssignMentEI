package com.yourname.scheduler.factory;

import com.yourname.scheduler.model.Priority;
import com.yourname.scheduler.model.Task;

import java.time.LocalTime;

public class TaskFactory {

    public static Task createTask(String description, LocalTime startTime, LocalTime endTime, Priority priority) {
        if (startTime.isAfter(endTime) || startTime.equals(endTime)) {
            throw new IllegalArgumentException("Error: End time must be after start time.");
        }

        return new Task(description, startTime, endTime, priority);
    }
}