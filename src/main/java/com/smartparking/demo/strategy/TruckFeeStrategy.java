package com.smartparking.demo.strategy;

import org.springframework.stereotype.Component;

@Component("TRUCK")
public class TruckFeeStrategy implements FeeStrategy {
    public double calculate(long hours) {
        return hours * 20;
    }
}