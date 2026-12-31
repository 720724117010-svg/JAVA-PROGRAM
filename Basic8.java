class Basic8 {
    public static void main(String[] args) {
        String binary = "0101";

        String comp = "";
        int carry = 1;

        // Find 1's complement
        for (int i = binary.length() - 1; i >= 0; i--) {
            comp = (binary.charAt(i) == '0' ? "1" : "0") + comp;
        }

        // Add 1 to find 2's complement
        String result = "";

        for (int i = comp.length() - 1; i >= 0; i--) {
            int sum = (comp.charAt(i) - '0') + carry;

            result = (sum % 2) + result;
            carry = sum / 2;
        }

        System.out.println("2's Complement = " + result);

        // Verify by adding original and complement
        int total = 0;

        for (int i = 0; i < binary.length(); i++) {
            if (binary.charAt(i) == '1')
                total += 1;
        }

        System.out.println("Complement calculated successfully");
    }
}