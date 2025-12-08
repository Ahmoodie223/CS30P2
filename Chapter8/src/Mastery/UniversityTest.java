/*
Program: UniversityTest.java     Last Date of this Revision: December 5, 2025
Purpose: Creates a UEmployee class that contains member variables for the university employee name and salary.
The UEmployee class should contain member methods for returning the employee name and salary.
Creates Faculty and Staff classes that inherit the UEmployee class. 
Author: Khaled Abbas
School: CHHS
Course: Computer Programming 30
*/

package Mastery;

public class UniversityTest
{
    public static void main(String[] args)
    {
        Faculty prof = new Faculty("Dr. Smith", 120000, "Computer Science");
        Staff clerk = new Staff("Jane Doe", 70000, "Programmer");

        System.out.println("Faculty Member:");
        System.out.println("Name: " + prof.getName());
        System.out.println("Salary: " + prof.getSalary());
        System.out.println("Department: " + prof.getDepartment());

        System.out.println();

        System.out.println("Staff Member:");
        System.out.println("Name: " + clerk.getName());
        System.out.println("Salary: " + clerk.getSalary());
        System.out.println("Job Title: " + clerk.getJobTitle());
    }
}
