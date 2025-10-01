package com.yourname.scheduler.model;

import java.time.LocalTime;

public class Task {
    private final String description;
    private final LocalTime startTime;
    private final LocalTime endTime;
    private final Priority priority;

    
    public Task(String description, LocalTime startTime, LocalTime endTime, Priority priority) {
        this.description = description;
        this.startTime = startTime;
        this.endTime = endTime;
        this.priority = priority;
    }


    public String getDescription() {
        return description;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public Priority getPriority() {
        return priority;
    }
    @Override
    public String toString() {
        return String.format("%s - %s: %s [%s]",
                this.startTime,
                this.endTime,
                this.description,
                this.priority.name()
        );
    }
}
