import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

class Expense {

    String paidBy;
    double amount;
    String purpose;

    public Expense(String paidBy, double amount, String purpose) {
        this.paidBy = paidBy;
        this.amount = amount;
        this.purpose = purpose;
    }

    public void displayExpense() {
        System.out.println(paidBy + " paid Rs. " + amount
                + " for " + purpose);
    }
}

public class MessBillSplitter {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayList<Expense> expenses = new ArrayList<>();
        HashMap<String, Double> balances = new HashMap<>();

        System.out.println("================================");
        System.out.println("       MESS BILL SPLITTER");
        System.out.println("================================");

        // Enter club or mess members

        System.out.print("Enter number of members: ");
        int totalMembers = Integer.parseInt(scanner.nextLine());

        if (totalMembers <= 0) {
            System.out.println("Number of members must be greater than zero.");
            scanner.close();
            return;
        }

        System.out.println("\nEnter member names:");

        for (int i = 1; i <= totalMembers; i++) {

            System.out.print("Enter name of member " + i + ": ");
            String name = scanner.nextLine().trim();

            if (name.isEmpty() || balances.containsKey(name)) {
                System.out.println("Invalid or duplicate name. Try again.");
                i--;
                continue;
            }

            balances.put(name, 0.0);
        }

        // Enter expenses

        System.out.print("\nEnter number of expenses: ");
        int totalExpenses = Integer.parseInt(scanner.nextLine());

        if (totalExpenses < 0) {
            System.out.println("Number of expenses cannot be negative.");
            scanner.close();
            return;
        }

        for (int i = 1; i <= totalExpenses; i++) {

            System.out.println("\nEnter Expense " + i);

            System.out.print("Who paid? ");
            String name = scanner.nextLine().trim();

            if (!balances.containsKey(name)) {
                System.out.println("Member not found. Please enter a registered member name.");
                i--;
                continue;
            }

            System.out.print("Enter amount: Rs. ");
            double amount = Double.parseDouble(scanner.nextLine());

            if (amount <= 0) {
                System.out.println("Amount must be greater than zero.");
                i--;
                continue;
            }

            System.out.print("Enter purpose: ");
            String purpose = scanner.nextLine();

            Expense expense = new Expense(name, amount, purpose);
            expenses.add(expense);

            balances.put(name, balances.get(name) + amount);
        }

        // Display expense details

        System.out.println("\n================================");
        System.out.println("         EXPENSE SUMMARY");
        System.out.println("================================");

        double totalAmount = 0;

        for (int i = 0; i < expenses.size(); i++) {

            expenses.get(i).displayExpense();
            totalAmount += expenses.get(i).amount;
        }

        System.out.printf("\nTotal expenses: Rs. %.2f%n", totalAmount);

        // Calculate each member's share

        double share = totalAmount / totalMembers;

        System.out.printf("Each member's share: Rs. %.2f%n", share);

        // Calculate net balances

        HashMap<String, Double> netBalances = new HashMap<>();

        for (String name : balances.keySet()) {

            double paid = balances.get(name);
            double balance = paid - share;

            netBalances.put(name, balance);
        }

        // Separate members who owe and who should receive money

        ArrayList<String> debtors = new ArrayList<>();
        ArrayList<String> creditors = new ArrayList<>();

        for (String name : netBalances.keySet()) {

            double balance = netBalances.get(name);

            if (balance < -0.005) {
                debtors.add(name);
            } else if (balance > 0.005) {
                creditors.add(name);
            }
        }

        // Display final settlement

        System.out.println("\n================================");
        System.out.println("        FINAL SETTLEMENT");
        System.out.println("================================");

        int debtorIndex = 0;
        int creditorIndex = 0;

        while (debtorIndex < debtors.size()
                && creditorIndex < creditors.size()) {

            String debtor = debtors.get(debtorIndex);
            String creditor = creditors.get(creditorIndex);

            double amountOwed = -netBalances.get(debtor);
            double amountToReceive = netBalances.get(creditor);

            double settlement = Math.min(amountOwed, amountToReceive);

            System.out.printf("%s should pay %s Rs. %.2f%n",
                    debtor, creditor, settlement);

            netBalances.put(debtor,
                    netBalances.get(debtor) + settlement);

            netBalances.put(creditor,
                    netBalances.get(creditor) - settlement);

            if (Math.abs(netBalances.get(debtor)) < 0.005) {
                debtorIndex++;
            }

            if (Math.abs(netBalances.get(creditor)) < 0.005) {
                creditorIndex++;
            }
        }

        if (debtors.isEmpty() && creditors.isEmpty()) {
            System.out.println("All members have settled their expenses.");
        }

        System.out.println("\nThank you for using Mess Bill Splitter!");

        scanner.close();
    }
}