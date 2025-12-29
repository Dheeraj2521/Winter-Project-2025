import java.util.ArrayList;
import java.util.Scanner;

class Expense {
    String category;
    String description;
    double amount;

    Expense(String category, String description, double amount) {
        this.category = category;
        this.description = description;
        this.amount = amount;
    }
}

public class ExpenseTracker {
    static ArrayList<Expense> expenses = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n--- Smart Daily Expense Tracker ---");
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. View Total Expense");
            System.out.println("4. Filter by Category");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addExpense();
                case 2 -> viewExpenses();
                case 3 -> totalExpense();
                case 4 -> filterByCategory();
                case 5 -> System.out.println("Thank you for using Expense Tracker!");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 5);
    }

    static void addExpense() {
        System.out.print("Enter category: ");
        String category = sc.nextLine();

        System.out.print("Enter description: ");
        String desc = sc.nextLine();

        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();

        expenses.add(new Expense(category, desc, amount));
        System.out.println("Expense added successfully!");
    }

    static void viewExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses recorded.");
            return;
        }

        for (Expense e : expenses) {
            System.out.println(e.category + " | " + e.description + " | ₹" + e.amount);
        }
    }

    static void totalExpense() {
        double total = 0;
        for (Expense e : expenses) {
            total += e.amount;
        }
        System.out.println("Total Expense: ₹" + total);
    }

    static void filterByCategory() {
        System.out.print("Enter category to filter: ");
        String cat = sc.nextLine();

        for (Expense e : expenses) {
            if (e.category.equalsIgnoreCase(cat)) {
                System.out.println(e.category + " | " + e.description + " | ₹" + e.amount);
            }
        }
    }
}
