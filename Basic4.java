public class Basic4 {
    public static void main(String[] args) {
        String a = "1100";
        String b = "0101";

        int size = 4;
        int carry = 0;
        String result = "";

        for (int i = size - 1; i >= 0; i--) {
            int sum = (a.charAt(i) - '0')
                    + (b.charAt(i) - '0') + carry;

            result = (sum % 2) + result;
            carry = sum / 2;
        }

        System.out.println("Sum = " + result);

        if (carry == 1)
            System.out.println("Overflow occurred");
        else
            System.out.println("No overflow");
    }
}