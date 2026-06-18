package com.smartparking.demo.strategy;

import org.springframework.stereotype.Component;

@Component("CAR")
public class CarFeeStrategy implements FeeStrategy {
    public double calculate(long hours) {
        return hours * 10;
    }
}