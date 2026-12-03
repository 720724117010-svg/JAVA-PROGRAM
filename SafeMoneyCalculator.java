import java.util.Scanner;

class Billing {

    static long toPaise(String rupees) {
        String parts[] = rupees.split("\\.");

        long rs = Long.parseLong(parts[0]);
        long ps = Long.parseLong(parts[1]);

        return rs * 100 + ps;
    }

    static long applyDiscount(long paise, int percent) {
        return (paise * (100 - percent) + 50) / 100;
    }

    static long addGst(long paise, int rate) {
        return (paise * (100 + rate) + 50) / 100;
    }

    static String format(long paise) {
        long rs = paise / 100;
        long ps = paise % 100;

        return "Rs. " + rs + "." + String.format("%02d", ps);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter amount in rupees: ");
        String amount = sc.next();

        long paise = toPaise(amount);

        System.out.println("Original Amount: " + format(paise));

        System.out.print("Enter discount percentage: ");
        int discount = sc.nextInt();

        long discounted = applyDiscount(paise, discount);

        System.out.println("After Discount: " + format(discounted));

        System.out.print("Enter GST percentage: ");
        int gst = sc.nextInt();

        long total = addGst(discounted, gst);

        System.out.println("Final Amount: " + format(total));

        sc.close();
    }
}