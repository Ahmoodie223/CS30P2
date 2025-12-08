/*
Program: Customer.java          Last Date of this Revision: December 1, 2025
Purpose: Creates PersonalAcct and BusinessAcct classes that inherit the Account class presented in Chapter 7.
A personal account requires a minimum balance of $100. If the balance falls below this amount, then
$2.00 is charged (withdrawn) to the account. A business account requires a minimum balance of $500,
otherwise the account is charged $10. 
Author: Khaled Abbas
School: CHHS
Course: Computer Programming 30
*/


package Mastery;

/**
 * Customer class.
 */
public class Customer {
    private String firstName, lastName;

    //create String variables street, city, province, postal code
    private String street, city, province, postalCode;

    /**
     * constructor
     * pre: none
     * post: A Customer object has been created. 
     * Customer data has been initialized with parameters.
     */
    public Customer(String fName, String lName) //modify constructor to include street, city, province, postal code
    {
        firstName = fName;
        lastName = lName;

        //reflect the changes in the parameter
        street = "";
        city = "";
        province = "";
        postalCode = "";
    }

    //create changeCity method that asks the user their city and records city in a variable above

    //create changeStreet method that asks the user their street and records street in a variable above

    //create changeProvince method that asks the user their province and records province in a variable above

    //create changePostalCode method that asks the user their postal code and records postal code in a variable above

    /** 
     * Returns a String that represents the Customer object.
     * pre: none
     * post: A string representing the Customer object has 
     * been returned.
     */
    public String toString() {
        String custString;

        //update this string so that it contains the street, city, province, and postal code
        custString = firstName + " " + lastName + "\n";
        return(custString);
    }
}
