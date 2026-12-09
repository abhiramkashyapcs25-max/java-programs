
class BusReservation {
    int seats = 1;

    void bookSeat() {
        if (seats > 0) {
            System.out.println(Thread.currentThread().getName()
                    + " is booking seat");

            try {
                Thread.sleep(100);
            } catch (Exception e) {
                System.out.println(e);
            }

            seats--;
            System.out.println(Thread.currentThread().getName()
                    + " booked seat");
        } else {
            System.out.println(Thread.currentThread().getName()
                    + " - No seats available");
        }
    }

    synchronized void bookSeatSync() {
        if (seats > 0) {
            System.out.println(Thread.currentThread().getName()
                    + " is booking seat");

            seats--;

            System.out.println(Thread.currentThread().getName()
                    + " booked seat");
        } else {
            System.out.println(Thread.currentThread().getName()
                    + " - No seats available");
        }
    }
}

class BusDemo {
    public static void main(String[] args) throws Exception {

        System.out.println("Abhiram Kashyap,1WA25CS008");
        System.out.println("WITHOUT SYNCHRONIZATION");

        BusReservation b1 = new BusReservation();

        Thread t1 = new Thread(() -> b1.bookSeat(), "Customer 1");
        Thread t2 = new Thread(() -> b1.bookSeat(), "Customer 2");

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("\nWITH SYNCHRONIZATION");

        BusReservation b2 = new BusReservation();

        Thread t3 = new Thread(() -> b2.bookSeatSync(), "Customer 1");
        Thread t4 = new Thread(() -> b2.bookSeatSync(), "Customer 2");

        t3.start();
        t4.start();

        t3.join();
        t4.join();
    }
}
