package com.practice.collection;

public class Petrol implements Fuel {
	
    private double price;

    public Petrol() {
        super();
    }

    public Petrol(double price) {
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
        return "Petrol";
    }

    public void accept() {
        System.out.println("Enter Petrol Price Per Litre:");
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
