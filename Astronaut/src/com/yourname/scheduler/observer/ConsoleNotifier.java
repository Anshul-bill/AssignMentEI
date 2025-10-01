package com.yourname.scheduler.observer;

public class ConsoleNotifier implements ScheduleObserver {

    @Override
    public void update(String message) {
        // Check if the message indicates an error to print to the correct stream.
        if (message.startsWith("Error:")) {
            System.err.println(message);
        } else {
            System.out.println(message);
        }
    }
}