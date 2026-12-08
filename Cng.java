package com.practice.collection;

import java.util.Scanner;

public class Cng implements Fuel {

    private double price;

    public Cng() {
        super();
    }

    public Cng(double price) {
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
        return "CNG";
    }

    public void accept() {
    	Scanner sc=new Scanner(System.in);
        System.out.println("Enter CNG Price Per Kg:");
        setPrice(sc.nextDouble());
    }

    public void show() {
        System.out.println("Fuel Name:" + fuelName());
        System.out.println("Price Per Kg:" + getPrice());
    }

    @Override
    public String toString() {
        return "Fuel Name:" + fuelName() + ", Price:" + price;
    }

}
