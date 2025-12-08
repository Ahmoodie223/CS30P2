package SkillBuilders;

import java.text.NumberFormat;
import java.util.Scanner;

public class Cresmart
{

    public static void payEmployee(Employee emp, double payArg)
    {
        NumberFormat money = NumberFormat.getCurrencyInstance();
        double pay;

        System.out.println(emp);
        pay = emp.pay(payArg);
        System.out.println(money.format(pay));
    }

    public static void main(String[] args)
    {
        Manager emp1 = new Manager("Jerry", "Rob", 60000);
        Associate emp2 = new Associate("Berry", "Bob", 30.00);

        Scanner input = new Scanner(System.in);

        String action;
        int empNum;
        double payArg;

        Employee emp = emp1;

        do
        {
            System.out.println("\n(E)mployee / (P)ay / (Q)uit");
            System.out.print("Enter choice: ");
            action = input.next();

            if (!action.equalsIgnoreCase("Q"))
            {
                System.out.print("Enter employee number (1 or 2): ");
                empNum = input.nextInt();

                switch (empNum)
                {
                    case 1:
                        emp = emp1;
                        break;
                    case 2:
                        emp = emp2;
                        break;
                    default:
                        System.out.println("Invalid employee number.");
                        continue;
                }

                if (action.equalsIgnoreCase("E"))
                {
                    System.out.println(emp);
                }
                else if (action.equalsIgnoreCase("P"))
                {
                    if (emp instanceof Manager)
                    {
                        System.out.println("Enter the pay period for the Manager(# of weeks):");
                    }
                    else if (emp instanceof Associate)
                    {
                        System.out.println("Enter the hours worked for the Associate:");
                    }

                    payArg = input.nextDouble();
                    payEmployee(emp, payArg);
                }
            }

        } while (!action.equalsIgnoreCase("Q"));


    }

}
