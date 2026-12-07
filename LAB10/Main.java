
import java.util.Scanner;

enum Result {
    PASS, FAIL, ABSENT
}

class Student {
    String USN;
    String Name;
    Integer Marks;
    Result Status;

    Student(String USN, String Name, Integer Marks) {
        this.USN = USN;
        this.Name = Name;
        this.Marks = Marks;

        // Unboxing
        int m = Marks;

        if (m == -1) {
            Status = Result.ABSENT;
        } else if (m >= 40) {
            Status = Result.PASS;
        } else {
            Status = Result.FAIL;
        }
    }

    void display() {
        System.out.println("\n----- EXAMINATION RESULT -----");
        System.out.println("USN : " + USN);
        System.out.println("Name : " + Name);
        System.out.println("Marks : " + Marks);
        System.out.println("Result Status : " + Status);
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter USN: ");
        String usn = sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Marks (-1 for Absent): ");
        int marks = sc.nextInt();

        // Autoboxing: int converted into Integer
        Integer m = marks;

        Student s = new Student(usn, name, m);

        s.display();

        System.out.println("\nNAME : KITTIKUMAR");
        System.out.println("USN : 1WN25CS111");

        sc.close();
    }
}
