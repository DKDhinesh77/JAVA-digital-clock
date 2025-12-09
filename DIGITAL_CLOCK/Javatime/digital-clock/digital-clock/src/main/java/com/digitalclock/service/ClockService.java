package com.digitalclock.service;

import java.time.LocalTime;

public class ClockService {
    private LocalTime currentTime;

    public ClockService() {
        this.currentTime = LocalTime.now();
    }

    public LocalTime getCurrentTime() {
        return currentTime;
    }

    public void updateTime() {
        this.currentTime = LocalTime.now();
    }
}