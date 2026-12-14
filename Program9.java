import java.util.Arrays;

class Program9 {
    static int findOrInsertionSlot(long[] a, int from, int to, long key) {
        int result = Arrays.binarySearch(a, from, to, key);

        return result >= 0 ? result : -result - 1;
    }

    public static void main(String[] args) {
        long[] a = {10, 20, 30, 40, 50};

        System.out.println(findOrInsertionSlot(a, 1, 4, 35));
    }
}