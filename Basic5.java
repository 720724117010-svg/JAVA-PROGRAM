class Basic5 {
    public static void main(String[] args) {
        String binary = "1010";
        int decimal = 0;
        int power = 1;

        for (int i = binary.length() - 1; i >= 0; i--) {
            int digit = binary.charAt(i) - '0';

            decimal = decimal + digit * power;
            power = power * 2;
        }

        System.out.println("Decimal = " + decimal);
    }
}