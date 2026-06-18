package com.smartparking.demo.observer;

import org.springframework.stereotype.Component;

@Component
public class AdminObserver implements ParkingObserver {

    @Override
    public void notify(String message) {
        System.out.println("ADMIN ALERT: " + message);
    }
}