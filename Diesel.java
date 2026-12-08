
package com.practice.collection;

import java.util.Scanner;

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
    	Scanner sc=new Scanner(System.in);
        System.out.println("Enter Diesel Price Per Litre:");
        setPrice(sc.nextDouble());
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
