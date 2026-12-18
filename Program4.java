import java.util.Arrays;

class Program4 {
    static double[] computeDailyBalances(double capital, double[] factors) {
        double[] balance = factors.clone();

        Arrays.parallelPrefix(balance, (a, b) -> a * b);

        Arrays.setAll(balance, i -> balance[i] * capital);

        return balance;
    }

    public static void main(String[] args) {
        double[] factors = {1.01, 0.99, 1.02};

        System.out.println(Arrays.toString(
            computeDailyBalances(1000, factors)));
    }
}