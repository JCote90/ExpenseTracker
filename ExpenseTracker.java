import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ExpenseTracker {

    public static void main(String[] args) {
        
        // -----------------------------
        // PURPOSE:
        // This program collects a list of expenses (description + amount),
        // then calculates total spending, average expense, and the Largest expense.
        // -----------------------------

        Scanner input = new Scanner(System.in);

        System.out.println("Expense Tracker");

        // -----------------------------
        // Get number of expenses (must be > 0)
        // -----------------------------
        int expenseCount = 0;
        boolean inputValid = false;

        while (!inputValid) {
            try {
                System.out.println("How many expenses would you like to enter? ");
                expenseCount = input.nextInt();

                if (expenseCount > 0) {
                    inputValid = true;
                } else {
                    System.out.println("Enter a number greater than 0.");
                }
            } catch (InputMismatchException ex) {
                System.out.println("Not a valid number.");
            } finally {
                // Clear bad input of leftover newline
                input.nextLine();
            }
        }

        // -----------------------------
        // Storage for expense data
        // -----------------------------
        ArrayList<String> descriptions = new ArrayList<>();
        ArrayList<Double> amounts = new ArrayList<>();

        // -----------------------------
        // Running stats
        // -----------------------------
        double totalSpending = 0.0;
        double largestAmount = -1.0;
        String largestDescription = "";

        // -----------------------------
        // Collect each expense
        // -----------------------------
        for (int i = 1; i <= expenseCount; i++) {

            System.out.println("\nEnter description for expense " + i + ": ");
            String desc = input.nextLine();

            // Get valid non-negative amount
            double amount = -1.0;
            boolean amountValid = false;

            while (!amountValid) {
                try {
                    System.out.println("Enter amount for expense " + i + ": ");
                    amount = input.nextDouble();

                    if (amount >= 0) {
                        amountValid = true;
                    } else {
                        System.out.println("Amount must be non-negative.");
                    }
                } catch (InputMismatchException ex) {
                    System.out.println("Not a valid amount.");
                } finally {
                    // Clear bad input of leftover newline
                    input.nextLine();
                }
            }

            // Store
            descriptions.add(desc);
            amounts.add(amount);

            // Update totals
            totalSpending = totalSpending + amount;

            // Track largest expense
            if (amount > largestAmount) {
                largestAmount = amount;
                largestDescription = desc;
            }
        }

        // -----------------------------
        // Calculations
        // -----------------------------
        double averageSpending = totalSpending / expenseCount;

        // -----------------------------
        // Output summary
        // -----------------------------
        System.out.println("\n----- Summary -----");
        System.out.println("Number of expenses: " + expenseCount);
        System.out.println("Total spending: " + totalSpending);
        System.out.println("Average expense: " + averageSpending);
        System.out.println("Largest expense: " + largestDescription + " (" + largestAmount + ")");

        // -----------------------------
        // Output full list
        // -----------------------------
        System.out.println("\n----- Expense List -----");
        for (int j = 0; j < descriptions.size(); j++) {
            System.out.println((j + 1) + ". " + descriptions.get(j) + " - " + amounts.get(j));
        }

        // Close scanner
        input.close();
    }
}