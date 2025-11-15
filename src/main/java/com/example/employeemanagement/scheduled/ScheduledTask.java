package com.example.employeemanagement.scheduled;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ScheduledTask {
    @Scheduled(fixedRate = 30000)
    public void logSystemRunning() {
        System.out.println("System is running");
    }
}
