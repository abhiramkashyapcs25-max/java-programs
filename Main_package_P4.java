
import transaction.Account;
import reports.Report;

public class Main_package_P4 {
    public static void main(String[] args) {
        System.out.println("Abhiram Kashyap,1WA25CS008");
        Account a = new Account(1001, 5000);

        a.deposit(2000);
        a.withdraw(1000);

        Report r = new Report();
        r.generate(a);
    }
}
