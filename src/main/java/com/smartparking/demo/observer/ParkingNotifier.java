package com.smartparking.demo.observer;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ParkingNotifier {

    private final List<ParkingObserver> observers;

    public ParkingNotifier(List<ParkingObserver> observers) {
        this.observers = observers;
    }

    public void notifyAll(String message) {
        observers.forEach(o -> o.notify(message));
    }
}