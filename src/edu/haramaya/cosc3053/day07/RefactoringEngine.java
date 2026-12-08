
package edu.haramaya.cosc3053.day07;

import edu.haramaya.cosc3053.day05.BankAccount;
import java.util.HashMap;
import java.util.Map;

public class RefactoringEngine {

    // TODO 7.1: Review previous concepts
    // TODO 7.2: Refactor account lookup and transfer methods

    // Store accounts using their account numbers
    private final Map<String, BankAccount> accounts =
            new HashMap<>();

    // Register a new account
    public boolean addAccount(BankAccount account) {

        if (account == null) {
            return false;
        }

        String accountNumber = account.getAccountNumber();

        if (accountNumber == null || accountNumber.isBlank()) {
            return false;
        }

        // Reject duplicate account numbers
        if (accounts.containsKey(accountNumber)) {
            return false;
        }

        accounts.put(accountNumber, account);

        return true;
    }

    // Find an account using its account number
    public BankAccount findAccount(String accountNumber) {

        if (accountNumber == null || accountNumber.isBlank()) {
            return null;
        }

        return accounts.get(accountNumber);
    }

    // Transfer money between two registered accounts
    public boolean transfer(
            String sourceNumber,
            String destinationNumber,
            double amount) {

        // Validate account numbers
        if (sourceNumber == null || destinationNumber == null) {
            return false;
        }

        if (sourceNumber.isBlank()
                || destinationNumber.isBlank()) {
            return false;
        }

        // Prevent self-transfer
        if (sourceNumber.equals(destinationNumber)) {
            return false;
        }

        // Validate amount
        if (!Double.isFinite(amount) || amount <= 0.0) {
            return false;
        }

        // Find both accounts
        BankAccount source = findAccount(sourceNumber);
        BankAccount destination = findAccount(destinationNumber);

        if (source == null || destination == null) {
            return false;
        }

        // Withdraw from source
        if (!source.withdraw(amount)) {
            return false;
        }

        // Deposit into destination
        if (destination.deposit(amount)) {
            return true;
        }

        // Rollback if destination deposit fails
        if (!source.deposit(amount)) {
            throw new IllegalStateException(
                    "Critical error: Transfer rollback failed."
            );
        }

        return false;
    }

    // TODO 7.1: Weekly synthesis
    public static void main(String[] args) {

        RefactoringEngine bank = new RefactoringEngine();

        BankAccount acc1 =
                new BankAccount("ACC-101", "Abebe", 500.0);

        BankAccount acc2 =
                new BankAccount("ACC-102", "Kebede", 200.0);

        bank.addAccount(acc1);
        bank.addAccount(acc2);

        // Account lookup
        BankAccount found = bank.findAccount("ACC-101");

        // Transfer functionality is available through:
        // bank.transfer("ACC-101", "ACC-102", 150.0);

        System.out.println(
                "=== DAY 07 WEEKLY REFACTORING & CATCH-UP COMPLETED ==="
        );
    }
}
