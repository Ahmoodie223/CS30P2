/*
Program: Truck.java      Last Date of this Revision: December 3, 2025
Purpose: Creates a Vehicle class that is an abstract class defining the general details and actions associated with
a vehicle. Creates Car, Truck, and Minivan classes that inherit the Vehicle class. The Car, Truck, and
Minivan classes should include additional members specific to the type of vehicle being represented.
Author: Khaled Abbas
School: CHHS
Course: Computer Programming 30
*/

package Mastery;

public class Truck extends Vehicle {

    private int towingCapacity;

    public Truck(String make, String model, int year, int towingCapacity) 
    {
        super(make, model, year);
        this.towingCapacity = towingCapacity;
    }

    public int getTowingCapacity() 
    {
        return towingCapacity;
    }

    public void honk() 
    {
       
    }
}