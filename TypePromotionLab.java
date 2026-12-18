class TypePromotion {

    public static void main(String[] args) {

       
        byte a = 10;
        byte b = 20;

        Object result1 = a + b;

        System.out.println("1. byte + byte = " + (a + b));
        System.out.println("Resulting type: " + result1.getClass().getSimpleName());


        
        char ch = 'A';
        int num = 10;

        Object result2 = ch + num;

        System.out.println("\n2. char + int = " + (ch + num));
        System.out.println("Resulting type: " + result2.getClass().getSimpleName());


        
        int x = 10;

        x *= 2.5;

        System.out.println("\n3. x *= 2.5");
        System.out.println("Result: " + x);
        System.out.println("Resulting type: " + ((Object) x).getClass().getSimpleName());


        
        int p = 5;
        int q = 2;

        Object result3 = p / q;
        Object result4 = (float) p / q;

        System.out.println("\n4. Integer Division: " + (p / q));
        System.out.println("Resulting type: " + result3.getClass().getSimpleName());

        System.out.println("Floating-point Division: " + ((float) p / q));
        System.out.println("Resulting type: " + result4.getClass().getSimpleName());


        
        int value = 16777217;

        float f = value;

        System.out.println("\n5. Original int value: " + value);
        System.out.println("Converted float value: " + f);
        System.out.println("Resulting type: " + ((Object) f).getClass().getSimpleName());
    }
}
