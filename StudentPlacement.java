
import java.util.*;

class Student {
    String USN, Name, Branch;
    double CGPA;

    Student(String USN, String Name, String Branch, double CGPA) {
        this.USN = USN;
        this.Name = Name;
        this.Branch = Branch;
        this.CGPA = CGPA;
    }

    void display() {
        System.out.println("USN: " + USN);
        System.out.println("Name: " + Name);
        System.out.println("Branch: " + Branch);
        System.out.println("CGPA: " + CGPA);
        System.out.println();
    }
}

class PlacementSystem {
    public static void main(String[] args) {

        ArrayList<Student> list = new ArrayList<>();

        HashMap<String, Student> map = new HashMap<>();

        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n1. Register Student");
            System.out.println("2. Search Student");
            System.out.println("3. Remove Student");
            System.out.println("4. Display All Students");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter USN: ");
                    String usn = sc.nextLine();

                    if (map.containsKey(usn)) {
                        System.out.println("Student already registered");
                        break;
                    }

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Branch: ");
                    String branch = sc.nextLine();

                    System.out.print("Enter CGPA: ");
                    double cgpa = sc.nextDouble();

                    Student s = new Student(usn, name, branch, cgpa);

                    list.add(s);
                    map.put(usn, s);

                    System.out.println("Student registered");
                    break;

                case 2:
                    System.out.print("Enter USN: ");
                    usn = sc.nextLine();

                    if (map.containsKey(usn)) {
                        map.get(usn).display();
                    } else {
                        System.out.println("Student not found");
                    }
                    break;

                case 3:
                    System.out.print("Enter USN: ");
                    usn = sc.nextLine();

                    if (map.containsKey(usn)) {
                        Student st = map.remove(usn);
                        list.remove(st);
                        System.out.println("Student removed");
                    } else {
                        System.out.println("Student not found");
                    }
                    break;

                case 4:
                    Iterator<Student> itr = list.iterator();

                    if (list.isEmpty()) {
                        System.out.println("No students registered");
                    }

                    while (itr.hasNext()) {
                        Student st = itr.next();
                        st.display();
                    }
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 5);

        sc.close();
    }
}
