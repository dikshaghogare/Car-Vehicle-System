package com.practice.collection;

public class ApplicationStart {

	public static void main(String[] args) {

		Car.selectOperation();
		
//		Without Stream API
		System.out.println("Total Cars: " + Car.countCars());
		System.out.println("Total Price: " + Car.printTotalCarPrice());
		System.out.println("Average Price: " + Car.printAverageCarPrice());
		System.out.println("Maximum Price: " + Car.printMaxCarPrice());
		System.out.println("Minimum Price: " + Car.printMinCarPrice());
		Car.printFuelCars("petrol");
		Car.printFuelCars("diesel");
		Car.printFuelCars("cng");
		Car.sortCarAscending();
		Car.sortCarDescending();

//		With Stream API
		Car.streamAllCars();
		Car.streamTotalPrice();
		Car.streamAveragePrice();
		Car.streamCountCars();
		Car.streamMaxPrice();
		Car.streamMinPrice();
		Car.streamFuelCars("Petrol");
		Car.streamFuelCars("diesel");
		Car.streamFuelCars("cng");
		System.out.println();
		Car.streamSortAscending();
		System.out.println();
		Car.streamSortDescending();

	}

}