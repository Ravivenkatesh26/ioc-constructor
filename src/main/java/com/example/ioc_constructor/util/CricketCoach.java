package com.example.ioc_constructor.util;

import org.springframework.stereotype.Component;

@Component
public class CricketCoach implements Coach{

    @Override
    public String getDailyWorkout() {
        return "Practice cover drive 1hr!!";
    }
}
