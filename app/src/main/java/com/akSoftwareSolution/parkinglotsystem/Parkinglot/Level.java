package com.akSoftwareSolution.parkinglotsystem.Parkinglot;

import java.util.ArrayList;
import java.util.List;

public class Level {
    int floorNumber;
    List<ParkingSpot>parkingSpots=new ArrayList<>();

    public Level(int floorNumber) {
        this.floorNumber = floorNumber;
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public void setFloorNumber(int floorNumber) {
        this.floorNumber = floorNumber;
    }

    public List<ParkingSpot> getParkingSpots() {
        return parkingSpots;
    }

    public void setParkingSpots(List<ParkingSpot> parkingSpots) {
        this.parkingSpots = parkingSpots;
    }

    public ParkingSpot getAvailableSpot(Vehicle vehicle)
    {
        System.out.println("vehicle :"+vehicle.vehicleType);
        for (ParkingSpot spot:parkingSpots){
            if (spot.spotType.name().equalsIgnoreCase(vehicle.vehicleType.name())&&!spot.occupied){
                return spot;
            }
        }
        return null;

    }

  public void addSpot(ParkingSpot spot) {
        parkingSpots.add(spot);
  }

  public ParkingSpot parkVehicle(Vehicle vehicle){
        ParkingSpot availableSpot=getAvailableSpot(vehicle);
        availableSpot.assigningVehicle(vehicle);
        return availableSpot;

  }



}
