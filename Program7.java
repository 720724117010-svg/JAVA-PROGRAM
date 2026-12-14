import java.util.Arrays;

class Program7 {
    static int compareUnsignedHeaders(byte[] a, byte[] b) {
        return Arrays.compareUnsigned(a, b);
    }

    public static void main(String[] args) {
        byte[] a = {(byte) 200};
        byte[] b = {(byte) 50};
        byte[] c = {(byte) 127};

        System.out.println(compareUnsignedHeaders(a, b) > 0);
        System.out.println(compareUnsignedHeaders(a, c) > 0);
    }
}
