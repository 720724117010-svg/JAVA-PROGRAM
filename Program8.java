import java.util.Arrays;

class Event {}

class Program8 {
    static Event[] growQueue(Event[] current, int newCapacity) {
        if (newCapacity < current.length)
            throw new IllegalArgumentException();

        return Arrays.copyOf(current, newCapacity);
    }

    public static void main(String[] args) {
        Event[] events = new Event[2];

        events = growQueue(events, 4);

        System.out.println(events.length);
    }
}