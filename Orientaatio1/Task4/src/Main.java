import java.util.LinkedList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LinkedList<Customer> queue = new LinkedList<>();
        boolean running = true;

        while (running) {
            System.out.println("Press \" 1 \" for queue, press \" 2 \" for dequeue, press \" 3 \" to end the program: ");
            int number = scanner.nextInt();

            switch (number) {
                case 1:
                    Customer asiakas = new Customer();
                    queue.addFirst(asiakas);
                    System.out.println("Customer " + asiakas.getId() + " joined the queue");
                    break;

                case 2:
                    if (queue.isEmpty()) {
                        System.out.println("The queue is empty");
                    }
                    else {
                        Customer remove = queue.removeLast();
                        remove.setEndTime(System.nanoTime());
                        System.out.println("Customer " + remove.getId() + " left the queue. Time spent: " + remove.getTimeSpent() + "ns");
                    }
                    break;

                case 3:
                    running = false;
                    System.out.println("Exiting");
                    break;
            }

        }
        scanner.close();

    }
}
