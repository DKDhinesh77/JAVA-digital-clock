package com.digitalclock.model;

import java.time.LocalTime;

public class Clock {
    private LocalTime time;

    public Clock() {
        this.time = LocalTime.now();
    }

    public LocalTime getTime() {
        return time;
    }

    public void updateTime() {
        this.time = LocalTime.now();
    }
}