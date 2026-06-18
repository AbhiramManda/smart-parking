package com.smartparking.demo.strategy;

import org.springframework.stereotype.Component;

@Component("EV")
public class EVFeeStrategy implements FeeStrategy {
    public double calculate(long hours) {
        return hours * 8;
    }
}