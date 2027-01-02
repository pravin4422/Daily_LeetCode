class Solution {
    private static final int MOD = 1_000_000_007;

    public int numPrimeArrangements(int n) {
        int prime = 0;

        for (int i = 2; i <= n; i++) {
            if (isPrime(i)) {
                prime++;
            }
        }

        int nonPrime = n - prime;

        long result = factorial(prime) * factorial(nonPrime) % MOD;

        return (int) result;
    }

    private boolean isPrime(int num) {
        if (num < 2) {
            return false;
        }

        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) {
                return false;
            }
        }

        return true;
    }

    private long factorial(int n) {
        long result = 1;

        for (int i = 2; i <= n; i++) {
            result = (result * i) % MOD;
        }

        return result;
    }
}