package com.digitalclock.services;

import java.time.LocalTime;

public class TimeService {
    public LocalTime fetchCurrentTime() {
        return LocalTime.now();
    }
}