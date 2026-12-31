class Basic7 {
    public static void main(String[] args) {
        int n = 27;
        String binary = "";

        while (n > 0) {
            binary = (n % 2) + binary;
            n = n / 2;
        }

        System.out.println("Binary = " + binary);

        int count = 0;
        int max = 0;

        for (int i = 0; i < binary.length(); i++) {
            if (binary.charAt(i) == '1') {
                count++;

                if (count > max)
                    max = count;
            } else {
                count = 0;
            }
        }

        System.out.println("Consecutive 1s = " + max);
    }
}