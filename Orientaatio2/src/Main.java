public class Main {
    public static void main(String[] args) {
        EventList list = new EventList();
        list.add(new Event(15, EventType.ARRIVAL));
        list.add(new Event(5, EventType.ARRIVAL));
        list.add(new Event(10, EventType.EXIT));
        list.add(new Event(35, EventType.EXIT));

        System.out.println("Next event: " + list.nextEvent());
        System.out.println("\nRemaining events in order:");
        list.printInOrder();
    }
}
