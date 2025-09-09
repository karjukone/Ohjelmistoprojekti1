import java.util.*;


public class EventList {
    private PriorityQueue<Event> queue = new PriorityQueue<>();

    public void add(Event e) {
        queue.add(e);
    }

    public Event nextEvent() {
        return queue.poll();
    }

    public void printInOrder() {
        List<Event> copy = new ArrayList<>(queue);
        Collections.sort(copy);
        for (Event e : copy) {
            System.out.println(e);
        }
    }
}
