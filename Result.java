
import java.util.Scanner;

enum Result {
    PASS, FAIL, ABSENT
}

class Student {
    String USN, Name;
    Integer Marks;
    Result status;

    void accept() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter USN: ");
        USN = sc.nextLine();

        System.out.print("Enter Name: ");
        Name = sc.nextLine();

        System.out.print("Enter Marks: ");
        Marks = sc.nextInt();  

        if (Marks == -1)
            status = Result.ABSENT;
        else if (Marks >= 40)
            status = Result.PASS;
        else
            status = Result.FAIL;
    }

    void display() {
        int m = Marks;   

        System.out.println("\nStudent Details");
        System.out.println("USN: " + USN);
        System.out.println("Name: " + Name);
        System.out.println("Marks: " + m);
        System.out.println("Result: " + status);
    }
}

class ExamDemo {
    public static void main(String[] args) {
        System.out.println("Abhiram Kashyap,1WA25CS008");
        Student s = new Student();

        s.accept();
        s.display();
    }
}
