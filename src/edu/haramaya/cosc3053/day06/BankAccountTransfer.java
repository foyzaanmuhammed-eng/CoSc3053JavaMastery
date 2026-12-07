
package edu.haramaya.cosc3053.day06;

import edu.haramaya.cosc3053.day05.BankAccount;

public class BankAccountTransfer {

    // TODO 6.1: Implement atomic transfer
    public static boolean transfer(
            BankAccount src,
            BankAccount dest,
            double amount) {

        // Step 1: Validate accounts
        if (src == null || dest == null) {
            System.out.println("Transfer rejected: Invalid account.");
            return false;
        }

        // Step 2: Prevent transferring to the same account
        if (src == dest) {
            System.out.println("Transfer rejected: Same account.");
            return false;
        }

        // Step 3: Validate amount
        if (!Double.isFinite(amount) || amount <= 0.0) {
            System.out.println("Transfer rejected: Invalid amount.");
            return false;
        }

        // Step 4: Withdraw from source account
        if (!src.withdraw(amount)) {
            System.out.println("Transfer failed: Withdrawal unsuccessful.");
            return false;
        }

        // Step 5: Deposit into destination account
        if (dest.deposit(amount)) {
            return true;
        }

        // Step 6: Rollback if destination deposit fails
        boolean rollbackSuccess = src.deposit(amount);

        if (!rollbackSuccess) {
            throw new IllegalStateException(
                    "Critical error: Transfer rollback failed!"
            );
        }

        System.out.println("Transfer failed: Withdrawal rolled back.");

        return false;
    }

    public static void main(String[] args) {

        BankAccount acc1 =
                new BankAccount("ACC-101", "Abebe", 500.0);

        BankAccount acc2 =
                new BankAccount("ACC-102", "Kebede", 200.0);

        boolean success = transfer(acc1, acc2, 150.0);

        System.out.println("Transfer Success: " + success);

        System.out.println(
                "ACC-101 Balance: $" + acc1.getBalance()
        );

        System.out.println(
                "ACC-102 Balance: $" + acc2.getBalance()
        );
    }
}

