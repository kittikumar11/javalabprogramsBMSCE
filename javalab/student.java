import java.util.Scanner;

class Student {
    String USN, Name;

    void accept(Scanner sc) {
        System.out.print("Enter USN: ");
        USN = sc.nextLine();

        System.out.print("Enter Name: ");
        Name = sc.nextLine();
    }

    void display() {
        System.out.println("USN: " + USN);
        System.out.println("Name: " + Name);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Student s1 = new Student();
        Student s2 = new Student();

        s1.accept(sc);
        s2.accept(sc);

        System.out.println("\n--- Student Details ---");
        s1.display();
        s2.display();

        System.out.println("\nName: KITTIKUMAR");
        System.out.println("USN: 1WN25CS111");

        sc.close();
    }
}
 
