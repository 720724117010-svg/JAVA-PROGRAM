import java.util.Arrays;

class Program5 {
    static void initWorkerIds(String[] ids, String prefix) {
        if (ids.length >= 10000)
            Arrays.parallelSetAll(ids, i -> prefix + String.format("%03d", i));
        else
            Arrays.setAll(ids, i -> prefix + String.format("%03d", i));
    }

    public static void main(String[] args) {
        String[] ids = new String[3];

        initWorkerIds(ids, "worker-");

        System.out.println(Arrays.toString(ids));
    }
}