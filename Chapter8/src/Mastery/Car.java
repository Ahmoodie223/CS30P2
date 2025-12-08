/*
Program: Car.java      Last Date of this Revision: December 3, 2025
Purpose: Creates a Vehicle class that is an abstract class defining the general details and actions associated with
a vehicle. Creates Car, Truck, and Minivan classes that inherit the Vehicle class. The Car, Truck, and
Minivan classes should include additional members specific to the type of vehicle being represented.
Author: Khaled Abbas
School: CHHS
Course: Computer Programming 30
*/
package Mastery;

public class Car extends Vehicle 
{

    private int numberOfDoors;

    public Car(String make, String model, int year, int numberOfDoors) 
    {
        super(make, model, year);
        this.numberOfDoors = numberOfDoors;
    }

    public int getNumberOfDoors() 
    {
        return numberOfDoors;
    }

    public void honk() 
    {
      
    }
}
