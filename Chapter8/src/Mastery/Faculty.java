/*
Program: Faculty.java      Last Date of this Revision: December 3, 2025
Purpose: Creates a UEmployee class that contains member variables for the university employee name and salary.
The UEmployee class should contain member methods for returning the employee name and salary.
Creates Faculty and Staff classes that inherit the UEmployee class. 
Author: Khaled Abbas
School: CHHS
Course: Computer Programming 30
*/

package Mastery;

public class Faculty extends UEmployee 
{

    private String department;

    public Faculty(String name, double salary, String department) 
    {
        super(name, salary);
        this.department = department;
    }

    public String getDepartment() 
    {
        return department;
    }
}
