public class Main {
    public static void main(String[] args) throws InterruptedException {
        long start = System.currentTimeMillis();
        Thread.sleep(1500);
        long end = System.currentTimeMillis();

        Customer KaijaK = new Customer(start, end);
        System.out.println("customer: " + KaijaK.getId() + " spent: " + KaijaK.getTimeSpent() + "ms");
    }
}
