
import java.util.Scanner;

class Student {
    String USN, Name;
    Scanner sc = new Scanner(System.in);

    void accept() {
        System.out.print("Enter USN: ");
        USN = sc.nextLine();

        System.out.print("Enter Name: ");
        Name = sc.nextLine();
    }

    void display() {
        System.out.println("USN: " + USN);
        System.out.println("Name: " + Name);
    }
}

public class Main_p1 {
    public static void main(String[] args) {
    System.out.println("Abhiram Kashyap,1WA25CS008");
        Student s[] = new Student[3];

        for (int i = 0; i < 3; i++) {
            s[i] = new Student();
            System.out.println("Enter Student " + (i + 1) + " Details:");
            s[i].accept();
        }

        System.out.println("\nStudent Details:");

        for (int i = 0; i < 3; i++) {
            s[i].display();
        }
        
    }
}
