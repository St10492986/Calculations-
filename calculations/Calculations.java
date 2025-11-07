/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calculations;

/**
 *
 * @author Zikhona
 */


public class Calculations extends Paye {

    private static final String[] MONTHS = {
        "January", "February", "March", "April", "May", "June",
        "July", "August", "September", "October", "November", "December"
    };
    private static final Scanner kb = new Scanner(System.in);

    public Calculations() {

        int grossMonthSalary;
        int grossYearSalary;
        double takeHome;

        System.out.println("Welcome to the take-home salary calculator");
        System.out.println("**********************************************************");
        System.out.println("Note: This only serves as a rough estimate, not definite amounts");
        System.out.println("**********************************************************");
        System.out.println("To continue press (y)");
        String cont = kb.nextLine();

        if (cont.equalsIgnoreCase("y")) {
            System.out.println("Please enter the month we are in:");
            String monthInput = kb.nextLine();

            System.out.println("Please enter your gross monthly salary:");
            grossMonthSalary = Integer.parseInt(kb.nextLine());

            grossYearSalary = grossMonthSalary * 12;

            if (grossYearSalary < 237100 && grossYearSalary > 12) {
                setTax(0.11);
            } else if (grossYearSalary < 370500 && grossYearSalary > 237100) {
                setTax(0.16);
            } else if (grossYearSalary < 512800 && grossYearSalary > 370500) {
                setTax(0.20);
            } else if (grossYearSalary < 673000 && grossYearSalary > 512800) {
                setTax(0.24);
            } else if (grossYearSalary < 857900 && grossYearSalary > 673000) {
                setTax(0.27);
            } else if (grossYearSalary < 1817000 && grossYearSalary > 857900) {
                setTax(0.34);
            } else if (grossYearSalary > 1817000) {
                setTax(0.35);
            } else if (grossYearSalary < 13) {
                System.out.println("*****************************************************");
                System.out.println("You're broke!");
                System.out.println("*****************************************************");
                System.exit(0);
            }

            setUIF(0.01);
            takeHome = grossMonthSalary - (grossMonthSalary * getTax()) - (grossMonthSalary * getUIF());

            System.out.println("**************************************************************");
            System.out.println("Your estimated take-home salary for the month of " + monthInput + " is: " + takeHome);
            System.out.println("Annual income estimated: " + grossYearSalary);
            System.out.println("Annual tax estimated: " + (grossYearSalary * getTax()));
            System.out.println("Monthly tax estimated: " + (grossYearSalary * getTax()));
            System.out.println("Monthly UIF contribution: " + (grossYearSalary * getUIF()));
            System.out.println("\n******************************************************");

            System.out.println("Would you like to do an estimated budget for the month? (y/n)");
            String input = kb.nextLine();

            if (input.equalsIgnoreCase("y")) {
                budget(takeHome, monthInput);
            } else {
                System.exit(0);
            }
        }
    }

    public static void budget(double takeHome, String monthInput) {
        int max = 35; // Max number of expenses
        double[] expensePrices = new double[max];
        String[] expenseNames = new String[max];

        System.out.println("Let's start budgeting");
        System.out.println("************************************************************");

        double totalExpenses = 0;

        for (int i = 0; i < max; i++) {
            System.out.println("Please enter the name of the expense #" + (i + 1));
            expenseNames[i] = kb.nextLine(); // Take name of expense

            System.out.println("Please enter the price of " + expenseNames[i]);
            expensePrices[i] = Double.parseDouble(kb.nextLine()); // Take expense price

            totalExpenses += expensePrices[i]; // Update total expenses

            // Check if user wants to add another expense
            System.out.println("Would you like to add another expense? (y/n)");
            String response = kb.nextLine();
            if (response.equalsIgnoreCase("n")) {
                break; // Exit the loop if the user doesn't want to add more
            }
        }

        // Display the budget and the remaining balance
        display(takeHome, totalExpenses, monthInput);
    }

    public static void display(double takeHome, double totalExpenses, String monthInput) {
        double moneyLeft = takeHome - totalExpenses;
        System.out.println("\n********** BUDGET SUMMARY FOR THE MONTH OF " + monthInput + " **********");
        System.out.println("Take-home Salary: " + takeHome);
        System.out.println("Total Expenses: " + totalExpenses);
        System.out.println("Money left: " + moneyLeft);
        System.out.println("************************************************************");
    }

    public static void main(String[] args) {
        // Create an instance of the Calculations class to run the program
         Calculations calculations = new Calculations();
        kb.close(); // Close the Scanner resource after usage
    }
}

    }
}
