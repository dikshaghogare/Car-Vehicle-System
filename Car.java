package com.practice.collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Scanner;

public class Car extends Vehicle implements Comparable<Car> {

	private Fuel fuel;
	static Scanner sc = new Scanner(System.in);
	static ArrayList<Car> Car_List = new ArrayList<Car>();

	public Car() {
		super();
	}

	public Car(int vehicleId, String vehicleName, double vehiclePrice, Fuel fuel) {
		super(vehicleId, vehicleName, vehiclePrice);
		this.fuel = fuel;
	}

	public Fuel getFuel() {
		return fuel;
	}

	public void setFuel(Fuel fuel) {
		this.fuel = fuel;
	}

	public void accept() {

		System.out.println("Enter Vehicle ID:");
		setVehicleId(sc.nextInt());

		System.out.println("Enter Vehicle Name:");
		setVehicleName(sc.next());

		System.out.println("Enter Vehicle Price:");
		setVehiclePrice(sc.nextDouble());
	}

	public void show() {
		System.out.println("Vehicle ID:" + getVehicleId());
		System.out.println("Vehicle Name:" + getVehicleName());
		System.out.println("Vehicle Price:" + getVehiclePrice());
		System.out.println("Fuel Details:");
		System.out.println(fuel);

	}

	@Override
	public String toString() {
		return "Vehicle ID:" + getVehicleId() + ", Vehicle Name:" + getVehicleName() + ", Vehicle Price:"
				+ getVehiclePrice() + ", Fuel:" + fuel;
	}

	public static void selectOperation() {
		int option;

		do {
			System.out.println("**************************");
			System.out.println("Operations to Perform:");
			System.out.println("1.Add Car");
			System.out.println("2.Search Car");
			System.out.println("3.Delete Car");
			System.out.println("4.Update Car");
			System.out.println("5.Show All Cars");
			System.out.println("6.Exit");
			System.out.println("------------------");
			System.out.println("Enter your Option:");
			option = sc.nextInt();

			switch (option) {

			case 1:
				addCar();
				break;

			case 2:
				searchCar();
				break;

			case 3:
				deleteCar();
				break;

			case 4:
				updateCar();
				break;

			case 5:
				showCar();
				break;

			case 6:
				System.out.println("Thank You...");
				break;

			default:
				System.out.println("Invalid Choice...");
			}

		} while (option != 6);
		System.out.println("**************************");

	}

	public static Fuel selectFuel() {

		int choice;
		Fuel f = null;

		System.out.println("------------------");
		System.out.println("Select Fuel:");
		System.out.println("1.Petrol");
		System.out.println("2.Diesel");
		System.out.println("3.CNG");
		System.out.println("------------------");
		System.out.println("Enter Your Choice:");
		choice = sc.nextInt();

		switch (choice) {

		case 1:
			Petrol p = new Petrol();
			p.accept();
			f = p;
			break;

		case 2:
			Diesel d = new Diesel();
			d.accept();
			f = d;
			break;

		case 3:
			Cng c = new Cng();
			c.accept();
			f = c;
			break;

		default:
			System.out.println("Invalid Fuel Choice");
		}
		return f;

	}

	public static void addCar() {
		Car c = new Car();
		c.accept();
		Fuel f = selectFuel();

		if (f != null) {
			c.setFuel(f);
			Car_List.add(c);
			System.out.println("Car Added Successfully");

		} else {
			System.out.println("Car Not Added");
		}

	}

	public static void searchCar() {
		System.out.println("Enter Vehicle ID:");
		int id = sc.nextInt();

		for (int k = 0; k < Car_List.size(); k++) {
			if (Car_List.get(k).getVehicleId() == id) {
				System.out.println("Car Found Successfully");
				Car_List.get(k).show();

				return;
			}
		}
		System.out.println("Car Not Found");
	}

	public static void deleteCar() {
		System.out.println("Enter Vehicle ID:");
		int id = sc.nextInt();

		for (int k = 0; k < Car_List.size(); k++) {
			if (Car_List.get(k).getVehicleId() == id) {
				Car_List.remove(k);
				System.out.println("Car Deleted Successfully");
				return;
			}
		}
		System.out.println("Car Not Found");
	}

	public static void updateCar() {
		System.out.println("Enter Vehicle ID to Update:");
		int id = sc.nextInt();
		for (int k = 0; k < Car_List.size(); k++) {
			if (Car_List.get(k).getVehicleId() == id) {

				System.out.println("Enter New Vehicle Name:");
				Car_List.get(k).setVehicleName(sc.next());

				System.out.println("Enter New Vehicle Price:");
				Car_List.get(k).setVehiclePrice(sc.nextDouble());

				System.out.println("Select New Fuel:");

				Fuel f = selectFuel();
				if (f != null) {
					Car_List.get(k).setFuel(f);
				}
				System.out.println("Car Updated Successfully");
				return;
			}
		}
		System.out.println("Car Not Found");
	}

	public static void showCar() {
		Collections.sort(Car_List);
		Iterator<Car> itr = Car_List.iterator();
		while (itr.hasNext()) {
			System.out.println("\nCar Details:");
			itr.next().show();
		}
	}

	public static void sortCarAscending() {
		Collections.sort(Car_List);
		showCar();
	}

	public static void sortCarDescending() {
		Collections.sort(Car_List, Collections.reverseOrder());
		showCar();
	}

	@Override
	public int compareTo(Car o) {
		// TODO Auto-generated method stub
		if (this.getVehiclePrice() > o.getVehiclePrice()) {
			return 1;
		} else if (this.getVehiclePrice() < o.getVehiclePrice()) {
			return -1;
		} else {
			return 0;
		}
	}

	public static double printTotalCarPrice() {
		Iterator<Car> itr = Car_List.iterator();
		double total = 0;
		while (itr.hasNext()) {
			Car c = itr.next();
			total = total + c.getVehiclePrice();
		}
		return total;
	}

	public static int countCars() {
		Iterator<Car> itr = Car_List.iterator();
		int count = 0;
		while (itr.hasNext()) {
			itr.next();
			count++;
		}
		return count;
	}

	public static double printAverageCarPrice() {
		if (countCars() == 0) {
			return 0;
		} else {
			double avg = Car.printTotalCarPrice() / Car.countCars();
			return avg;
		}

	}

	public static double printMaxCarPrice() {
		if (Car_List.isEmpty()) {
			return 0;
		}
		Iterator<Car> itr = Car_List.iterator();
		double max = itr.next().getVehiclePrice();
		while (itr.hasNext()) {
			Car c = itr.next();
			if (max < c.getVehiclePrice()) {
				max = c.getVehiclePrice();
			}
		}
		return max;
	}

	public static double printMinCarPrice() {
		if (Car_List.isEmpty()) {
			return 0;
		}
		Iterator<Car> itr = Car_List.iterator();
		double min = itr.next().getVehiclePrice();
		while (itr.hasNext()) {
			Car c = itr.next();
			if (min > c.getVehiclePrice()) {
				min = c.getVehiclePrice();
			}
		}
		return min;
	}

	public static void printFuelCars(String fuel) {
		Iterator<Car> itr = Car_List.iterator();
		while (itr.hasNext()) {
			Car c = itr.next();
			if (c.getFuel() != null && c.getFuel().fuelName().equalsIgnoreCase(fuel)) {
				c.show();
			}
		}
	}
	
	
	public static void streamAllCars() {
	    Car_List.stream()
	            .forEach(c -> System.out.println(c));
	}

	public static void streamTotalPrice() {
	    double total = Car_List.stream()
	            .mapToDouble(c -> c.getVehiclePrice())
	            .sum();

	    System.out.println("Total Price: " + total);
	}

	public static void streamAveragePrice() {
	    double avg = Car_List.stream()
	            .mapToDouble(c -> c.getVehiclePrice())
	            .average()
	            .orElse(0);

	    System.out.println("Average Price: " + avg);
	}

	public static void streamCountCars() {
	    long count = Car_List.stream()
	            .count();

	    System.out.println("Total Cars: " + count);
	}

	public static void streamMaxPrice() {
	    double max = Car_List.stream()
	            .mapToDouble(c -> c.getVehiclePrice())
	            .max()
	            .orElse(0);

	    System.out.println("Maximum Price: " + max);
	}

	public static void streamMinPrice() {
	    double min = Car_List.stream()
	            .mapToDouble(c -> c.getVehiclePrice())
	            .min()
	            .orElse(0);

	    System.out.println("Minimum Price: " + min);
	}

	public static void streamFuelCars(String fuel) {
	    Car_List.stream()
	            .filter(c -> c.getFuel() != null &&
	                    c.getFuel().fuelName().equalsIgnoreCase(fuel))
	            .forEach(c -> System.out.println(c));
	}

	public static void streamSortAscending() {
	    Car_List.stream()
	            .sorted((c1, c2) -> Double.compare(
	                    c1.getVehiclePrice(), c2.getVehiclePrice()))
	            .forEach(c -> System.out.println(c));
	}

	public static void streamSortDescending() {
	    Car_List.stream()
	            .sorted((c1, c2) -> Double.compare(
	                    c2.getVehiclePrice(), c1.getVehiclePrice()))
	            .forEach(c -> System.out.println(c));
	}
}
