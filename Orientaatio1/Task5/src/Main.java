public class Main {
    public static void main(String[] args) {
        ServicePoint sp = new ServicePoint();
        CustomerGenerator gen = new CustomerGenerator();

        gen.createCustomers(sp, 9);
        sp.serve();

        sp.getAvgServiceTime(gen.getCustomerCount());
    }
}
