package reports;

import transaction.Account;

public class Reports {
    public void generate(Account a) {
        System.out.println("\n--- Transaction Report ---");
        System.out.println("Account Number: " + a.accountNumber);
        System.out.println("Balance: " + a.balance);
    }
}