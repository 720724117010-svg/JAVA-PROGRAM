class BitTricks {

    
    static void swap(int a, int b) {
        System.out.println("Before Swap: a = " + a + ", b = " + b);

        a = a ^ b;
        b = a ^ b;
        a = a ^ b;

        System.out.println("After Swap: a = " + a + ", b = " + b);
    }

    
    static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

  
    static int countSetBits(int n) {
        int count = 0;

        while (n > 0) {
            count = count + (n & 1);
            n = n >> 1;
        }

        return count;
    }

    
    static boolean isOdd(int n) {
        return (n & 1) == 1;
    }

    
    static int multiplyBy8(int n) {
        return n << 3;
    }

   
    static int divideBy4(int n) {
        return n >> 2;
    }

    public static void main(String[] args) {

        swap(10, 20);

        System.out.println("\nPower of 2 (8): " + isPowerOfTwo(8));
        System.out.println("Power of 2 (10): " + isPowerOfTwo(10));

        System.out.println("\nSet bits in 15: " + countSetBits(15));
        System.out.println("Set bits in 7: " + countSetBits(7));
        System.out.println("Set bits in 10: " + countSetBits(10));

        System.out.println("\nIs 7 Odd? " + isOdd(7));
        System.out.println("Is 8 Odd? " + isOdd(8));

        System.out.println("\n5 * 8 = " + multiplyBy8(5));
        System.out.println("10 * 8 = " + multiplyBy8(10));

        System.out.println("\n20 / 4 = " + divideBy4(20));
        System.out.println("40 / 4 = " + divideBy4(40));

        int x = -8;

        System.out.println("\nRight Shift (>>): " + (x >> 1));
        System.out.println("Unsigned Right Shift (>>>): " + (x >>> 1));
    }
}
