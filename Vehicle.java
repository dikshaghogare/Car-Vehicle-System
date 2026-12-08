package com.practice.collection;

public abstract class Vehicle {

    private int vehicleId;
    private String vehicleName;
    private double vehiclePrice;

    public Vehicle() {
        super();
    }

    public Vehicle(int vehicleId, String vehicleName, double vehiclePrice) {
        super();
        this.vehicleId = vehicleId;
        this.vehicleName = vehicleName;
        this.vehiclePrice = vehiclePrice;
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(int vehicleId) {
        this.vehicleId = vehicleId;
    }

    public String getVehicleName() {
        return vehicleName;
    }

    public void setVehicleName(String vehicleName) {
        this.vehicleName = vehicleName;
    }

    public double getVehiclePrice() {
        return vehiclePrice;
    }

    public void setVehiclePrice(double vehiclePrice) {
        this.vehiclePrice = vehiclePrice;
    }
    
    public abstract void accept();
    
    public abstract void show();

}
