
class BusReservation {
    int availableSeats = 1;

    // Without synchronization
    void bookSeatWithoutSync(String customer) {
        if (availableSeats > 0) {
            System.out.println(customer + " is trying to book the seat.");

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(e);
            }

            availableSeats--;
            System.out.println(customer + " successfully booked the seat.");
        } else {
            System.out.println(customer + " failed to book. Seat not available.");
        }
    }

    // With synchronization
    synchronized void bookSeatWithSync(String customer) {
        if (availableSeats > 0) {
            System.out.println(customer + " is trying to book the seat.");

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(e);
            }

            availableSeats--;
            System.out.println(customer + " successfully booked the seat.");
        } else {
            System.out.println(customer + " failed to book. Seat not available.");
        }
    }
}

class Customer extends Thread {
    BusReservation bus;
    boolean sync;

    Customer(BusReservation bus, String name, boolean sync) {
        super(name);
        this.bus = bus;
        this.sync = sync;
    }

    public void run() {
        if (sync) {
            bus.bookSeatWithSync(getName());
        } else {
            bus.bookSeatWithoutSync(getName());
        }
    }
}

public class Main {
    public static void main(String[] args) throws InterruptedException {

        System.out.println("WITHOUT SYNCHRONIZATION");

        BusReservation bus1 = new BusReservation();

        Customer c1 = new Customer(bus1, "Customer 1", false);
        Customer c2 = new Customer(bus1, "Customer 2", false);

        c1.start();
        c2.start();

        c1.join();
        c2.join();

        System.out.println("\nWITH SYNCHRONIZATION");

        BusReservation bus2 = new BusReservation();

        Customer c3 = new Customer(bus2, "Customer 3", true);
        Customer c4 = new Customer(bus2, "Customer 4", true);

        c3.start();
        c4.start();

        c3.join();
        c4.join();

        System.out.println("NAME : KITTIKUMAR");
        System.out.println("USN : 1WN25CS111");
    }
}
