public class Basic3 {
    public static void main(String[] args) {
        int n = 10;
        int count = 0;
        String binary = "";

        while (n > 0) {
            int rem = n % 2;

            if (rem == 1)
                count++;

            binary = rem + binary;
            n = n / 2;
        }

        System.out.println("Binary = " + binary);

        if (count % 2 == 0)
            System.out.println("Even number of 1s");
        else
            System.out.println("Odd number of 1s");
    }
}
