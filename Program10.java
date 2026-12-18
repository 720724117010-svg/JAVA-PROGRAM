import java.util.*;

class Program10 {
    static List<String> resetShiftRoster(String[] roster, String role) {
        Arrays.fill(roster, role);
        return Arrays.asList(roster);
    }

    public static void main(String[] args) {
        String[] roster = {"Ram", "John", "Sam"};

        List<String> list = resetShiftRoster(roster, "OPEN");

        list.set(1, "WORK");

        System.out.println(Arrays.toString(roster));

        try {
            list.add("Tom");
        } catch (UnsupportedOperationException e) {
            System.out.println("Cannot add elements");
        }
    }
}