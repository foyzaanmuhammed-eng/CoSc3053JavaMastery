package billisa.handWrite.code;

public class bankAccount {
    private final String accountNumber;
    private String accountHolder;
    private double balance;
    private static final double MINIMUM_BALANCE = 25.00;
    public bankAccount(String accountNumber, String accountHolder, double initialDeposit) {
        if(accountNumber==null||accountNumber.isBlank()) {
        throw new IllegalArgumentException(
                "Account number cannot be empty."
        );


        }
        if(accountHolder==null||accountHolder.isBlank()){
        throw new IllegalArgumentException( "Account holderer cannot be empty.");
        }
        if (initialDeposit<MINIMUM_BALANCE||(!Double.isFinite(initialDeposit))){
            throw new IllegalArgumentException("initial deposit cannot be less than "+MINIMUM_BALANCE);
        }
        this.accountNumber =accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialDeposit;
    }
    public boolean deposit(double amount) {
        if (!Double.isFinite(amount) || amount < 0.00) {
            System.out.println("amount must be greater than: 0.00");

            return false;
        }

        if (!Double.isFinite(balance + amount)) {
            System.out.println(
                    "REJECTED: Balance limit exceeded."
            );
            return false;
        }
            balance += amount;
        System.out.printf(
                "SUCCESS: Deposited $%.2f -> New Balance: $%.2f%n",
                amount, balance
        );

        return true;
    }
    }

}
