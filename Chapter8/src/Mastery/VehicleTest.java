/*
Program: VehicleTest.Java    Last Date of this Revision: December 5, 2025
Purpose: Creates a Vehicle class that is an abstract class defining the general details and actions associated with
a vehicle. Creates Car, Truck, and Minivan classes that inherit the Vehicle class. The Car, Truck, and
Minivan classes should include additional members specific to the type of vehicle being represented.
Author: Khaled Abbas
School: CHHS
Course: Computer Programming 30
*/
package Mastery;

public class VehicleTest
{
    public static void main(String[] args)
    {
        Car car = new Car("Porsche", "911 Turbo S", 2023, 2);
      
        Truck truck = new Truck("Ford", "Raptor", 2022, 8000);
      
        Minivan van = new Minivan("Toyota", "Sienna", 2021, 7);

        System.out.println("Car:");
       
        System.out.println("Make: " + car.getMake());
        System.out.println("Model: " + car.getModel());
        System.out.println("Year: " + car.getYear());
        System.out.println("Doors: " + car.getNumberOfDoors());

        System.out.println();

        System.out.println("Truck:");
        System.out.println("Make: " + truck.getMake());
       
        System.out.println("Model: " + truck.getModel());
        System.out.println("Year: " + truck.getYear());
        System.out.println("Towing Capacity: " + truck.getTowingCapacity());

        System.out.println();

        System.out.println("Minivan:");
        System.out.println("Make: " + van.getMake());
      
        System.out.println("Model: " + van.getModel());
      
        System.out.println("Year: " + van.getYear());
       
        System.out.println("Seating Capacity: " + van.getSeatingCapacity());
    }
}
