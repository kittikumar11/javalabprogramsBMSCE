import transaction.Account;
import reports.Reports;

class accountNumberuntNumber {
    public static void main(String[] args) {
        Account a = new Account(1001, 5000);

        a.deposit(2000);
        a.withdraw(1000);

        Reports r = new Reports();
        r.generate(a);

        System.out.println("\nName: KITTIKUMAR");
        System.out.println("USN: 1WN25CS111");
    }
}