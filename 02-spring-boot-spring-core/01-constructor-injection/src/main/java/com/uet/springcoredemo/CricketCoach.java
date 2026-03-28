package com.uet.springcoredemo;

import org.springframework.stereotype.Component;

@Component("PlayCricket")
public class CricketCoach implements Coach{

    @Override
    public String getDailyWorkout() {
        return "Practice fast bowling for 15 minutes";
    }
}
