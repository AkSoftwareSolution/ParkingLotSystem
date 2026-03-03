package com.akSoftwareSolution.parkinglotsystem.Parkinglot;

import androidx.annotation.NonNull;

import java.util.ArrayList;
import java.util.List;

public class ParkingLot {
List<Level> levelList=new ArrayList<>();


public void addLevels(Level level){
    levelList.add(level);

}

public void freeSpot(ParkingSpot parkingSpot){
    parkingSpot.occupied=false;
    parkingSpot.vehicle=null;

}

public ParkingSpot findParkingSpot(Vehicle vehicle)
{
    ParkingSpot availableSpot=null;

    for (Level level:levelList){
        availableSpot=level.getAvailableSpot(vehicle);
        if (availableSpot!=null) break;
    }

    if (availableSpot==null){
        throw new RuntimeException("Parking is full.....");
    }
    return availableSpot;

}


public void unParkedVehicle(@NonNull Ticket ticket){
    ParkingSpot parkingSpot=ticket.getParkingSpot();
    parkingSpot.removeVehicle(ticket.vehicle);

}


public Ticket parkVehicle(Vehicle vehicle){
    ParkingSpot availableSpot=findParkingSpot(vehicle);
    availableSpot.assigningVehicle(vehicle);

    return new Ticket(vehicle,availableSpot);
}



}
