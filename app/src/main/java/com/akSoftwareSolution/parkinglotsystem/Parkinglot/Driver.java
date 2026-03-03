package com.akSoftwareSolution.parkinglotsystem.Parkinglot;

public class Driver {
    public static  void main(String[] args) {
        ParkingLot parkingLot =new ParkingLot();
        Level level=new Level(1);

        level.addSpot(new ParkingSpot("101",SpotType.BIKE));
        level.addSpot(new ParkingSpot("102",SpotType.CAR));
        level.addSpot(new ParkingSpot("103",SpotType.TRUCK));

        parkingLot.addLevels(level);


        Vehicle bike=new Bike("UP-67ch89");
        Vehicle car=new Car("UP-67ch80");
        Vehicle truck=new Truck("UP-67ch82");


        Ticket t1=parkingLot.parkVehicle(bike);
        Ticket t2=parkingLot.parkVehicle(car);
        Ticket t3=parkingLot.parkVehicle(truck);

        System.out.println("parked bike"+t1.getId()+"  "+t1.getParkingSpot().getSpotId());




    }
}
