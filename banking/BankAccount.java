
package banking;

public class BankAccount {

    private String accountNumber;
    private String accountHolder;
    private String accountType;
    private double balance;

     public BankAccount() {
        this("ACC000", "Default Holder", "Savings", 0.0);
    }

    public BankAccount(String accountNumber, String accountHolder,
                       String accountType, double balance) {

        setAccountNumber(accountNumber);
        setAccountHolder(accountHolder);
        setAccountType(accountType);

        if (balance < 0) {
            throw new IllegalArgumentException("Invalid balance");
        }

        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public String getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

    public void setAccountNumber(String accountNumber) {
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Account number cannot be empty");
        }
        this.accountNumber = accountNumber;
    }

    public void setAccountHolder(String accountHolder) {
        if (accountHolder == null || accountHolder.trim().isEmpty()) {
            throw new IllegalArgumentException("Account holder cannot be empty");
        }
        this.accountHolder = accountHolder;
    }

    public void setAccountType(String accountType) {
        if (accountType == null ||
            (!accountType.equalsIgnoreCase("Savings") &&
             !accountType.equalsIgnoreCase("Current"))) {
            throw new IllegalArgumentException("Invalid account type");
        }
        this.accountType = accountType;
    }

    // Deposit method
    public boolean deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount");
            return false;
        }

        balance += amount;
        System.out.println("Deposit successful");
        return true;
    }
    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            System.out.println("Invalid withdrawal");
            return false;
        }

        balance -= amount;
        System.out.println("Withdrawal successful");
        return true;
    }

    public void displayAccountDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Type: " + accountType);
        System.out.println("Balance: " + balance);
    }
}
