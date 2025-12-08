/*
Program: Minivan.java      Last Date of this Revision: December 3, 2025
Purpose: Creates a Vehicle class that is an abstract class defining the general details and actions associated with
a vehicle. Creates Car, Truck, and Minivan classes that inherit the Vehicle class. The Car, Truck, and
Minivan classes should include additional members specific to the type of vehicle being represented.
Author: Khaled Abbas
School: CHHS
Course: Computer Programming 30
*/


package Mastery;

public class Minivan extends Vehicle 
{

    private int seatingCapacity;

    public Minivan(String make, String model, int year, int seatingCapacity) 
    {
        super(make, model, year);
        this.seatingCapacity = seatingCapacity;
    }

    public int getSeatingCapacity() 
    {
        return seatingCapacity;
    }

    public void honk() 
    {
       
    }
}
