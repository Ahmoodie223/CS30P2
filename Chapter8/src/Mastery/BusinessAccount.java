/*
Program: BusinessAccount.java          Last Date of this Revision: December 2, 2025
Purpose: Creates PersonalAcct and BusinessAcct classes that inherit the Account class presented in Chapter 7.
A personal account requires a minimum balance of $100. If the balance falls below this amount, then
$2.00 is charged (withdrawn) to the account. A business account requires a minimum balance of $500,
otherwise the account is charged $10. 
Author: Khaled Abbas
School: CHHS
Course: Computer Programming 30
*/



package Mastery;

public class BusinessAccount extends Account
{
    private static final double MIN_BALANCE = 500.0;
    private static final double FEE = 10.0;

    public BusinessAccount(double bal, String fName, String lName)
    {
        super(bal, fName, lName);
    }

    public BusinessAccount(String ID)
    {
        super(ID);
    }

    public void withdrawal(double amt)
    {
        super.withdrawal(amt);

        if (getBalance() < MIN_BALANCE)
        {
            super.withdrawal(FEE);
        }
    }
}
