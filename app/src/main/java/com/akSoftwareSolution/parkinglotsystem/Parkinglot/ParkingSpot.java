package com.akSoftwareSolution.parkinglotsystem.Parkinglot;

import androidx.annotation.NonNull;

public class ParkingSpot {
    String spotId;
    SpotType spotType;
    boolean occupied;
    Vehicle vehicle;

    public ParkingSpot(String spotId, SpotType spotType) {
        this.spotId = spotId;
        this.spotType = spotType;
        this.occupied = false;
        this.vehicle = null;
    }

    public String getSpotId() {
        return spotId;
    }

    public void setSpotId(String spotId) {
        this.spotId = spotId;
    }

   public boolean canFitVehicle(@NonNull Vehicle vehicle){
        if (spotType.name().equalsIgnoreCase(vehicle.vehicleType.name())&&!occupied){
            return true;
        }
        return false;

   }//--------------canFitVehicle end here -----------------------------------


   public void assigningVehicle(Vehicle vehicle)
   {
       occupied=true;
       this.vehicle=vehicle;

   }

   public void removeVehicle(Vehicle vehicle)
   {
       occupied=false;
       this.vehicle=null;
   }


}
