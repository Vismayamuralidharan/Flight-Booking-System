package com.flightbookingsystem;

import java.util.ArrayList;
import java.util.Scanner;

public class FlightBookingApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Admin admin = new Admin("Thiru");

        ArrayList<Passenger> passengers = new ArrayList<>();
        ArrayList<Flight> flights = new ArrayList<>();
        ArrayList<Booking> bookings = new ArrayList<>();

        flights.add(new Flight("AI101", "Chennai", "Delhi", 3500));
        flights.add(new Flight("EK505", "Mumbai", "Dubai", 8500));
        flights.add(new Flight("ING202", "Pune", "Kolkata", 4500));

        int passengerIdCounter = 1;

        while (true) {
        	 admin.showMenu();
        	    System.out.println("Enter your choice:");
        	    int choice = sc.nextInt();
        	    sc.nextLine();

        	    switch(choice) {
        	        case 1:
        	        	System.out.println("Enter passenger name");
        	        	String pname = sc.nextLine();
        	        	System.out.println("Enter contact");
        	        	String contact = sc.nextLine();
        	        	
        	        	passengers.add(new Passenger(passengerIdCounter++, pname, contact));
        	        	System.out.println("Passenger Registered!");
        	            break;
        	        case 2:
        	        	System.out.println("Available Flights:");
        	        	for(Flight f: flights) {
        	        	    System.out.println(f.getFlightNo() + ": " + f.getSource() + "-> " + f.getDestination() + ": Rs." + f.getPrice());
        	        	}

        	        	
        	            break;
        	        case 3:
        	        	if(passengers.isEmpty()) {
        	        	    System.out.println("Register a Passenger");
        	        	    break;
        	        	}

        	        	System.out.println("Passengers List:");
        	        	for(Passenger p: passengers) {
        	        	    System.out.println(p.getId() + ": " + p.getName());
        	        	}

        	        	System.out.println("Enter Passeng ID:");
        	        	int pid = sc.nextInt();
        	        	sc.nextLine();
        	        	
        	        	Passenger selectedPassenger = null;
        	        	for(Passenger p: passengers) {
        	        		if(p.getId() == pid) {
        	        			selectedPassenger = p;
        	        			break;
        	        		}
        	        	}
        	        	break;
        	        case 4:
        	        	System.out.println("Invalid choice");
        	        	break;
        	        case 5:
        	        	break;
        	        case 6:
        	        	System.out.println("Exiting....");
        	        	sc.close();
        	        	System.exit(0);
        	        	break;
        	        default:
        	        	System.out.println("Invalid choice"); 
        }
    }
  }
}
