/*
Program: BankTest.java         Last Date of this Revision: December 2, 2025
Purpose: Creates PersonalAcct and BusinessAcct classes that inherit the Account class presented in Chapter 7.
A personal account requires a minimum balance of $100. If the balance falls below this amount, then
$2.00 is charged (withdrawn) to the account. A business account requires a minimum balance of $500,
otherwise the account is charged $10. 
Author: Khaled Abbas
School: CHHS
Course: Computer Programming 30
*/

package Mastery;

public class BankTest
{
    public static void main(String[] args)
    {
        PersonalAccount pAcct = new PersonalAccount(150.0, "John", "Smith");
        BusinessAccount bAcct = new BusinessAccount(800.0, "Acme", "Corp");

        System.out.println("=== Personal Account BEFORE withdrawal ===");
        System.out.println(pAcct);
        System.out.println();

        // This should drop the balance below 100 and trigger the $2 fee
        pAcct.withdrawal(60.0);

        System.out.println("=== Personal Account AFTER withdrawal ===");
        System.out.println(pAcct);
        System.out.println();

        System.out.println("=== Business Account BEFORE withdrawal ===");
        System.out.println(bAcct);
        System.out.println();

        // This should drop the balance below 500 and trigger the $10 fee
        bAcct.withdrawal(350.0);

        System.out.println("=== Business Account AFTER withdrawal ===");
        System.out.println(bAcct);
    }
}
