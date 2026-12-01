import java.util.Scanner;

class SeatAlreadyBookedException extends Exception {
    SeatAlreadyBookedException(String message) {
        super(message);
    }
}

class Reservation {
    boolean seats[] = new boolean[10];

    void reserveSeat(int seatNumber)
            throws SeatAlreadyBookedException {

        if (seatNumber < 1 || seatNumber > 10) {
            throw new IllegalArgumentException("Invalid Seat Number");
        }

        if (seats[seatNumber - 1]) {
            throw new SeatAlreadyBookedException("Seat Already Booked");
        }

        seats[seatNumber - 1] = true;

        System.out.println("Seat " + seatNumber + " Booked Successfully");
    }
}

class RailwayReservation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Reservation r = new Reservation();

        try {
            System.out.print("Enter Seat Number: ");
            int seat = sc.nextInt();

            r.reserveSeat(seat);

            System.out.print("Enter Seat Number Again: ");
            seat = sc.nextInt();

            r.reserveSeat(seat);
        }
        catch (SeatAlreadyBookedException e) {
            System.out.println(e.getMessage());
        }
        catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        catch (java.util.InputMismatchException e) {
            System.out.println("Incorrect Input! Enter a Number.");
        }
        finally {
            System.out.println("Transaction Completed.");
            sc.close();
        }

        System.out.println("\nName: KITTIKUMAR");
        System.out.println("USN: 1WN25CS111");
    }
}