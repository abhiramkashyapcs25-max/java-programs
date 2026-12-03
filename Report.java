
package reports;

import transaction.Account;

public class Report {

    public void generate(Account a) {
        System.out.println("\nTransaction Report");
        System.out.println("Account Number: " + a.getAccountNumber());
        System.out.println("Available Balance: " + a.getBalance());
    }
}
