import java.util.Arrays;

class Program3 {
    static int firstDiffIndex(byte[] a, byte[] b) {
        return Arrays.mismatch(a, b);
    }

    public static void main(String[] args) {
        byte[] a = {10, 20, 30};
        byte[] b = {10, 20, 40};

        System.out.println(firstDiffIndex(a, b));
    }
}