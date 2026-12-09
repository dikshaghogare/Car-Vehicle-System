package com.practice.collection;

public class Diesel implements Fuel {

    private double price;

    public Diesel() {
        super();
    }

    public Diesel(double price) {
        super();
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String fuelName() {
        return "Diesel";
    }

    public void accept() {
        System.out.println("Enter Diesel Price Per Litre:");
        setPrice(Car.sc.nextDouble());
    }

    public void show() {
        System.out.println("Fuel Name:" + fuelName());
        System.out.println("Price Per Litre:" + getPrice());
    }

    @Override
    public String toString() {
        return "Fuel Name:" + fuelName() + ", Price:" + price;
    }

}
