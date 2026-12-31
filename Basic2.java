class Basic2 {
    public static void main(String[] args) {
        String a = "1010";
        String b = "0011";

        String comp = "";
        int carry = 1;

        for (int i = b.length() - 1; i >= 0; i--) {
            comp = (b.charAt(i) == '0' ? "1" : "0") + comp;
        }

        String result = "";
        int i = a.length() - 1;
        int j = comp.length() - 1;

        while (i >= 0) {
            int sum = (a.charAt(i--) - '0')
                    + (comp.charAt(j--) - '0') + carry;

            result = (sum % 2) + result;
            carry = sum / 2;
        }

        System.out.println("Difference = " + result);
    }
}