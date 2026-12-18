import java.util.Arrays;

class Program {
    static boolean areSheetsEqual(Object[][] a, Object[][] b) {
        return Arrays.deepEquals(a, b);
    }

    static int sheetDigest(Object[][] grid) {
        return Arrays.deepHashCode(grid);
    }

    public static void main(String[] args) {
        Object[][] a = {{"Ram", 20, new Object[]{10, 20}}};
        Object[][] b = {{"Ram", 20, new Object[]{10, 20}}};

        System.out.println(areSheetsEqual(a, b));
        System.out.println(sheetDigest(a) == sheetDigest(b));
    }
}