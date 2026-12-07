
import java.util.LinkedList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LinkedList<String> busStops = new LinkedList<>();

        int choice;

        do {
            System.out.println("\n--- BUS ROUTE MANAGEMENT ---");
            System.out.println("1. Add at Beginning");
            System.out.println("2. Add at End");
            System.out.println("3. Add at Specific Position");
            System.out.println("4. Remove by Stop Name");
            System.out.println("5. Remove by Position");
            System.out.println("6. Search Bus Stop");
            System.out.println("7. Display Route");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter bus stop: ");
                    String first = sc.nextLine();
                    busStops.addFirst(first);
                    System.out.println("Stop added successfully.");
                    break;

                case 2:
                    System.out.print("Enter bus stop: ");
                    String last = sc.nextLine();
                    busStops.addLast(last);
                    System.out.println("Stop added successfully.");
                    break;

                case 3:
                    System.out.print("Enter position (1-based): ");
                    int pos = sc.nextInt();
                    sc.nextLine();

                    if (pos >= 1 && pos <= busStops.size() + 1) {
                        System.out.print("Enter bus stop: ");
                        String stop = sc.nextLine();
                        busStops.add(pos - 1, stop);
                        System.out.println("Stop added successfully.");
                    } else {
                        System.out.println("Invalid position.");
                    }
                    break;

                case 4:
                    System.out.print("Enter stop name to remove: ");
                    String removeStop = sc.nextLine();

                    if (busStops.remove(removeStop)) {
                        System.out.println("Stop removed successfully.");
                    } else {
                        System.out.println("Bus stop not found.");
                    }
                    break;

                case 5:
                    System.out.print("Enter position to remove (1-based): ");
                    int removePos = sc.nextInt();

                    if (removePos >= 1 && removePos <= busStops.size()) {
                        busStops.remove(removePos - 1);
                        System.out.println("Stop removed successfully.");
                    } else {
                        System.out.println("Invalid position.");
                    }
                    break;

                case 6:
                    System.out.print("Enter stop to search: ");
                    String searchStop = sc.nextLine();

                    if (busStops.contains(searchStop)) {
                        System.out.println("Bus stop found.");
                    } else {
                        System.out.println("Bus stop not found.");
                    }
                    break;

                case 7:
                    System.out.println("Bus Route: " + busStops);
                    break;

                case 8:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 8);

        System.out.println("\nNAME : KITTIKUMAR");
        System.out.println("USN : 1WN25CS111");

        sc.close();
    }
}
