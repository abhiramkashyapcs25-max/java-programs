
import java.util.Scanner;

class EmailOperations {
    public static void main(String[] args) {
        System.out.println("Abhiram Kashyap,1WA25CS008");
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter email address: ");
        String email = sc.nextLine();

        System.out.print("Enter prefix: ");
        String prefix = sc.nextLine();

        System.out.print("Enter character or sequence to search: ");
        String search = sc.nextLine();

        System.out.print("Enter another email address: ");
        String email2 = sc.nextLine();

        System.out.println("Length: " + email.length());

        int pos = email.indexOf('@');
        String username = email.substring(0, pos);
        System.out.println("Username: " + username);

        String domain = email.substring(pos + 1);
        System.out.println("Domain: " + domain);

        if (domain.equals("bmsce.ac.in"))
            System.out.println("Belongs to BMSCE");
        else
            System.out.println("Not a BMSCE email");

        System.out.println("Lowercase: " + email.toLowerCase());

        if (email.startsWith(prefix))
            System.out.println("Email starts with prefix");
        else
            System.out.println("Email does not start with prefix");

        if (email.endsWith("bmsce.ac.in"))
            System.out.println("Valid domain ending");
        else
            System.out.println("Invalid domain ending");

        System.out.println("Updated email: " +
            email.replace("bmsce.ac.in", "cse.bmsce.ac.in"));

        if (email.contains(search))
            System.out.println("Sequence found");
        else
            System.out.println("Sequence not found");

        System.out.println("Trimmed email: " + email.trim());

        if (email.trim().equalsIgnoreCase(email2.trim()))
            System.out.println("Both emails are identical");
        else
            System.out.println("Emails are different");

        sc.close();
    }
}
