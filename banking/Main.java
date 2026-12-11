
package banking;

public class Main {

    public static void main(String[] args) {

        BankAccount account1 = new BankAccount();

        account1.setAccountNumber("001");
        account1.setAccountHolder("Alice");
        account1.setAccountType("Savings");

        BankAccount account2 = new BankAccount(
            "002", "Brian", "Current", 10000
        );

        System.out.println("FIRST ACCOUNT");
        account1.displayAccountDetails();

        System.out.println("\nAccount Holder: "
                + account1.getAccountHolder());

        System.out.println("Current Balance: "
                + account1.getBalance());

        System.out.println("\n DEPOSIT");
        account1.deposit(5000);
        System.out.println("\nWITHDRAWAL");
        account1.withdraw(2000);

        System.out.println("\n INVALID TRANSACTIONS");
        account1.deposit(-500);
        account1.withdraw(100000);

        System.out.println("\n UPDATED FIRST ACCOUNT");
        account1.displayAccountDetails();

        System.out.println("\nSECOND ACCOUNT");
        account2.displayAccountDetails();
    }
}
