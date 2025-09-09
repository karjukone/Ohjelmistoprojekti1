import java.util.LinkedList;


public class ServicePoint {
    LinkedList<Customer> queue = new LinkedList<>();
    long avgServiceTime = 0;


    public void addToQueue(Customer a) {
        a.setStartTime(System.nanoTime());
        queue.addFirst(a);
    }

    public Customer removeFromQueue() {
        Customer c = queue.removeLast();
        c.setEndTime(System.nanoTime());
        return c;
    }

    public void serve () {
        while (!queue.isEmpty()) {
            try {
                long serviceTime = ((long) (Math.random() * 1000000000L)) / 1000000;

                Thread.sleep(serviceTime / 1000000);
                avgServiceTime += serviceTime;

                Customer c = removeFromQueue();
                System.out.println("Customer " + c.getId() +
                        " waited " + c.getTimeSpent() + " ms");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public void getAvgServiceTime(int customerCount) {
        System.out.println("Average waiting time for: " + customerCount + " customers is " + avgServiceTime / customerCount + " ms.");
    }
}