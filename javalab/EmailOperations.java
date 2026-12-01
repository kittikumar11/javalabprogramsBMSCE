import java.util.Scanner;

class EmailOperations {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Email Address: ");
        String email = sc.nextLine();

        email = email.trim();

        System.out.println("Length: " + email.length());

        int pos = email.indexOf("@");

        if (pos != -1) {
            String username = email.substring(0, pos);
            String domain = email.substring(pos + 1);

            System.out.println("Username: " + username);
            System.out.println("Domain: " + domain);

            if (domain.equalsIgnoreCase("bmsce.ac.in"))
                System.out.println("Valid BMSCE Email");
            else
                System.out.println("Not a BMSCE Email");
        } else {
            System.out.println("Invalid Email Format");
        }

        String lower = email.toLowerCase();
        System.out.println("Lowercase Email: " + lower);

        System.out.print("Enter Prefix: ");
        String prefix = sc.nextLine();

        if (email.startsWith(prefix))
            System.out.println("Email Starts With Prefix");
        else
            System.out.println("Email Does Not Start With Prefix");

        if (email.toLowerCase().endsWith("bmsce.ac.in"))
            System.out.println("Email Ends With Valid Domain");
        else
            System.out.println("Invalid Domain Ending");

        String updated = email.replace(
            "bmsce.ac.in", "cse.bmsce.ac.in"
        );

        System.out.println("Updated Email: " + updated);

        System.out.print("Enter Character/Sequence to Search: ");
        String search = sc.nextLine();

        if (email.contains(search))
            System.out.println("Sequence Found");
        else
            System.out.println("Sequence Not Found");

        System.out.println("Trimmed Email: " + email);

        System.out.print("Enter Another Email: ");
        String email2 = sc.nextLine();

        if (email.equalsIgnoreCase(email2.trim()))
            System.out.println("Both Emails Are Identical");
        else
            System.out.println("Emails Are Different");

        System.out.println("\nName: KITTIKUMAR");
        System.out.println("USN: 1WN25CS111");

        sc.close();
    }
}