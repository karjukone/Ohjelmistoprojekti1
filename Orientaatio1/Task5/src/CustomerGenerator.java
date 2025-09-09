public class CustomerGenerator {

    private static int customerCount = 0;

    public void createCustomers(ServicePoint point, int count) {
        for (int i = 0; i < count; i++) {
            customerCount++;
            Customer c = new Customer();
            point.addToQueue(c);
            try {
                Thread.sleep(50);  // 1000 ms = 1s
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public int getCustomerCount() {
        return customerCount;
    }
}
