package com.akSoftwareSolution.parkinglotsystem.Parkinglot;

import android.os.Build;

import java.time.LocalDateTime;

public class Ticket {
    int id;
    Vehicle vehicle;
    ParkingSpot parkingSpot;
    LocalDateTime entryTime;
    static int counter=0;

    public Ticket(Vehicle vehicle, ParkingSpot parkingSpot) {
        this.id=++counter;
        this.vehicle=vehicle;
        this.parkingSpot=parkingSpot;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            this.entryTime=LocalDateTime.now();
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public ParkingSpot getParkingSpot() {
        return parkingSpot;
    }

    public void setParkingSpot(ParkingSpot parkingSpot) {
        this.parkingSpot = parkingSpot;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public void setEntryTime(LocalDateTime entryTime) {
        this.entryTime = entryTime;
    }

    public static int getCounter() {
        return counter;
    }

    public static void setCounter(int counter) {
        Ticket.counter = counter;
    }
}
