/*
Program: Staff.java     Last Date of this Revision: December 2, 2025
Purpose: Creates a UEmployee class that contains member variables for the university employee name and salary.
The UEmployee class should contain member methods for returning the employee name and salary.
Creates Faculty and Staff classes that inherit the UEmployee class. 
Author: Khaled Abbas
School: CHHS
Course: Computer Programming 30
*/

package Mastery;

public class Staff extends UEmployee 
{

    private String jobTitle;

    public Staff(String name, double salary, String jobTitle) 
    {
        super(name, salary);
        this.jobTitle = jobTitle;
    }

    public String getJobTitle() 
    {
        return jobTitle;
    }
}
