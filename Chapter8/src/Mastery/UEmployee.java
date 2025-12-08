/*
Program: Uemployee.java     Last Date of this Revision: December 5, 2025
Purpose: Creates a UEmployee class that contains member variables for the university employee name and salary.
The UEmployee class should contain member methods for returning the employee name and salary.
Creates Faculty and Staff classes that inherit the UEmployee class. 
Author: Khaled Abbas
School: CHHS
Course: Computer Programming 30
*/


package Mastery;

public class UEmployee 
{

    private String name;
    private double salary;

    public UEmployee(String name, double salary) 

    {
      
    	this.name = name;
      
        this.salary = salary;
   
    }

    public String getName() 
   
    {
        return name;
   
    }

    public double getSalary() 
  
    {
        return salary;
   
    }
}
