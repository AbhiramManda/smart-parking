package com.smartparking.demo.strategy;

import org.springframework.stereotype.Component;

@Component("BIKE")
public class BikeFeeStrategy implements FeeStrategy {
    public double calculate(long hours) {
        return hours * 5;
    }
}