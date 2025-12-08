/*
Program: Vehicle.java   Last Date of this Revision: December 4, 2025
Purpose: Creates a Vehicle class that is an abstract class defining the general details and actions associated with
a vehicle. Creates Car, Truck, and Minivan classes that inherit the Vehicle class. The Car, Truck, and
Minivan classes should include additional members specific to the type of vehicle being represented.
Author: Khaled Abbas
School: CHHS
Course: Computer Programming 30
*/

package Mastery;

public abstract class Vehicle 
{

    private String make;
    private String model;
    private int year;

    public Vehicle(String make, String model, int year) 
    {
        this.make = make;
        this.model = model;
        this.year = year;
    }

    public String getMake() 
    {
        return make;
    }

    public String getModel() 
    {
        return model;
    }

    public int getYear() 
    {
        return year;
    }

    public abstract void honk();
}

