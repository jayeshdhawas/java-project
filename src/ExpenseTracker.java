import java.util.ArrayList;
import java.util.Scanner;

// Personal Expense Tracker - simple console-based Java mini project.
class Expense {
    private int id;
    private String date;
    private String category;
    private String description;
    private double amount;

    public Expense(int id, String date, String category,
                   String description, double amount) {
        this.id = id;
        this.date = date;
        this.category = category;
        this.description = description;
        this.amount = amount;
    }

    public int getId() {
        return id;
    }

    public double getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    public void display() {
        System.out.printf("%-6d %-12s %-15s %-22s Rs. %.2f%n",
                id, date, category, description, amount);
    }
}

public class ExpenseTracker {
    private static final Scanner input = new Scanner(System.in);
    private static final ArrayList<Expense> expenses = new ArrayList<>();
    private static int nextId = 1;

    public static void main(String[] args) {
        boolean running = true;

        System.out.println("================================");
        System.out.println("       PERSONAL EXPENSE TRACKER");
        System.out.println("================================");

        while (running) {
            showMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addExpense();
                    break;
                case 2:
                    viewExpenses();
                    break;
                case 3:
                    showTotalExpenses();
                    break;
                case 4:
                    searchByCategory();
                    break;
                case 5:
                    deleteExpense();
                    break;
                case 6:
                    running = false;
                    System.out.println("Thank you for using Expense Tracker!");
                    break;
                default:
                    System.out.println("Invalid choice. Please choose 1 to 6.");
            }
        }

        input.close();
    }

    private static void showMenu() {
        System.out.println("\\n----------- MENU -----------");
        System.out.println("1. Add an expense");
        System.out.println("2. View all expenses");
        System.out.println("3. View total spending");
        System.out.println("4. Search by category");
        System.out.println("5. Delete an expense");
        System.out.println("6. Exit");
    }

    private static void addExpense() {
        String date = readText("Enter date (DD-MM-YYYY): ");
        String category = readText("Enter category (Food/Travel/Shopping etc.): ");
        String description = readText("Enter description: ");
        double amount = readAmount("Enter amount in Rs.: ");

        Expense expense = new Expense(nextId, date, category, description, amount);
        expenses.add(expense);
        System.out.println("Expense added successfully. Expense ID: " + nextId);
        nextId++;
    }

    private static void viewExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses have been added yet.");
            return;
        }

        printHeading();
        for (Expense expense : expenses) {
            expense.display();
        }
    }

    private static void showTotalExpenses() {
        double total = 0;

        for (Expense expense : expenses) {
            total += expense.getAmount();
        }

        System.out.printf("Total spending: Rs. %.2f%n", total);
    }

    private static void searchByCategory() {
        String category = readText("Enter category to search: ");
        boolean found = false;

        for (Expense expense : expenses) {
            if (expense.getCategory().equalsIgnoreCase(category)) {
                if (!found) {
                    printHeading();
                }
                expense.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No expenses found in this category.");
        }
    }

    private static void deleteExpense() {
        int id = readInt("Enter expense ID to delete: ");
        Expense foundExpense = null;

        for (Expense expense : expenses) {
            if (expense.getId() == id) {
                foundExpense = expense;
                break;
            }
        }

        if (foundExpense == null) {
            System.out.println("Expense ID not found.");
        } else {
            expenses.remove(foundExpense);
            System.out.println("Expense deleted successfully.");
        }
    }

    private static void printHeading() {
        System.out.printf("%-6s %-12s %-15s %-22s %s%n",
                "ID", "DATE", "CATEGORY", "DESCRIPTION", "AMOUNT");
        System.out.println("--------------------------------------------------------------------------");
    }

    private static int readInt(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static double readAmount(String message) {
        while (true) {
            System.out.print(message);
            try {
                double amount = Double.parseDouble(input.nextLine().trim());
                if (amount > 0) {
                    return amount;
                }
                System.out.println("Amount must be greater than zero.");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid amount.");
            }
        }
    }

    private static String readText(String message) {
        while (true) {
            System.out.print(message);
            String value = input.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("This field cannot be empty.");
        }
    }
}
